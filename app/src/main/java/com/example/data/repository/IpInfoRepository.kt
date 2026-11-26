package com.example.data.repository

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import org.json.JSONObject
import java.net.Inet4Address
import java.net.Inet6Address
import java.net.NetworkInterface
import java.util.concurrent.TimeUnit

data class LocalNetworkInterfaceInfo(
    val interfaceName: String,
    val ipAddress: String,
    val isIpv6: Boolean,
    val isPrivateRange: Boolean
)

data class PublicIpGeoInfo(
    val publicIp: String,
    val city: String,
    val region: String,
    val country: String,
    val isp: String,
    val approximateLat: Double?,
    val approximateLon: Double?
)

class IpInfoRepository {

    private val okHttpClient = OkHttpClient.Builder()
        .connectTimeout(12, TimeUnit.SECONDS)
        .readTimeout(12, TimeUnit.SECONDS)
        .build()

    /**
     * Reads only local device network interface addresses on-device.
     * Makes zero network calls and never transmits user IP anywhere.
     */
    suspend fun readLocalInterfaces(): List<LocalNetworkInterfaceInfo> = withContext(Dispatchers.IO) {
        val list = mutableListOf<LocalNetworkInterfaceInfo>()
        runCatching {
            val interfaces = NetworkInterface.getNetworkInterfaces()?.toList().orEmpty()
            for (iface in interfaces) {
                if (!iface.isUp || iface.isLoopback) continue
                for (addr in iface.inetAddresses.toList()) {
                    if (addr.isLoopbackAddress) continue
                    val hostAddr = addr.hostAddress?.substringBefore('%').orEmpty()
                    if (hostAddr.isBlank()) continue
                    val isIpv6 = addr is Inet6Address
                    val isPrivate = addr.isSiteLocalAddress ||
                        addr.isLinkLocalAddress ||
                        (addr is Inet4Address && isRfc1918(hostAddr))
                    list += LocalNetworkInterfaceInfo(
                        interfaceName = iface.displayName ?: iface.name,
                        ipAddress = hostAddr,
                        isIpv6 = isIpv6,
                        isPrivateRange = isPrivate
                    )
                }
            }
        }
        list
    }

    /**
     * Strictly optional and ONLY invoked when user explicitly taps the consented lookup button.
     */
    suspend fun fetchConsentedPublicIpInfo(): PublicIpGeoInfo = withContext(Dispatchers.IO) {
        val request = Request.Builder()
            .url("https://ipwho.is/")
            .header("Accept", "application/json")
            .build()

        okHttpClient.newCall(request).execute().use { response ->
            if (!response.isSuccessful) {
                throw IllegalStateException("Public IP lookup returned HTTP ${response.code}")
            }
            val body = response.body?.string().orEmpty()
            val json = JSONObject(body)
            if (json.has("success") && !json.optBoolean("success", true)) {
                throw IllegalStateException(json.optString("message", "Lookup failed"))
            }
            val connection = json.optJSONObject("connection")
            PublicIpGeoInfo(
                publicIp = json.optString("ip", "Unavailable"),
                city = json.optString("city", "Unknown"),
                region = json.optString("region", "Unknown"),
                country = json.optString("country", "Unknown"),
                isp = connection?.optString("isp")?.ifBlank { null }
                    ?: connection?.optString("org")?.ifBlank { null }
                    ?: "Unknown ISP",
                approximateLat = if (json.has("latitude")) json.optDouble("latitude") else null,
                approximateLon = if (json.has("longitude")) json.optDouble("longitude") else null
            )
        }
    }

    private fun isRfc1918(ip: String): Boolean {
        if (ip.startsWith("10.") || ip.startsWith("192.168.")) return true
        if (ip.startsWith("172.")) {
            val second = ip.split(".").getOrNull(1)?.toIntOrNull() ?: return false
            return second in 16..31
        }
        return false
    }
}
