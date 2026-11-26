package com.example.core

import java.net.URI
import java.util.Locale

enum class UrlRiskLevel {
    LOW_HEURISTIC_RISK,
    CAUTION,
    HIGH_SUSPICIOUS_INDICATORS,
    INVALID
}

data class UrlFinding(
    val title: String,
    val detail: String,
    val isWarning: Boolean
)

data class UrlAnalysisResult(
    val originalInput: String,
    val normalizedUrl: String,
    val host: String,
    val isHttps: Boolean,
    val riskScore: Int,
    val riskLevel: UrlRiskLevel,
    val summary: String,
    val disclaimer: String,
    val findings: List<UrlFinding>
)

object UrlSafetyAnalyzer {

    private val shortenerDomains = setOf(
        "bit.ly", "tinyurl.com", "t.co", "goo.gl", "ow.ly", "rb.gy",
        "cutt.ly", "is.gd", "buff.ly", "shorturl.at", "tiny.cc"
    )

    private val riskyTlds = setOf(
        "tk", "ml", "ga", "cf", "gq", "xyz", "top", "click", "zip",
        "mov", "icu", "work", "buzz", "support", "rest", "cam"
    )

    private val impersonatedKeywords = listOf(
        "paytm", "phonepe", "gpay", "googlepay", "bhim", "upi",
        "sbi", "hdfc", "icici", "axis", "kotak", "aadhaar", "pan",
        "paypal", "amazon", "flipkart", "netflix", "whatsapp",
        "instagram", "facebook", "microsoft", "apple", "google"
    )

    private val officialSafeExamples = setOf(
        "google.com", "www.google.com", "github.com", "developer.android.com",
        "firebase.google.com", "owasp.org", "cybercrime.gov.in", "npci.org.in",
        "rbi.org.in", "cert-in.org.in", "wikipedia.org", "en.wikipedia.org"
    )

    private val urgencyKeywords = listOf(
        "verify", "urgent", "suspend", "blocked", "kyc", "update",
        "reward", "lottery", "winner", "claim", "refund", "secure-login",
        "signin", "unlock", "bonus", "cashback", "free-gift"
    )

    private val sensitiveParamKeys = listOf(
        "otp=", "pin=", "password=", "pass=", "cvv=", "card=",
        "redirect=", "next=", "returnurl=", "token="
    )

    private val ipv4Regex = Regex("""^(\d{1,3}\.){3}\d{1,3}$""")

    fun analyze(rawInput: String, language: AppLanguage = AppLanguage.HINGLISH): UrlAnalysisResult {
        val trimmed = rawInput.trim()
        val disclaimerText = tr(
            language,
            hinglish = "Zaroori Suchna: Heuristic checks har khatre ko nahi pakad sakte. Koi bhi automated tool kisi website ke 100% safe hone ki guarantee nahi de sakta.",
            english = "Important Notice: Heuristic checks cannot detect every threat. No automated URL check can guarantee that a website is 100% safe.",
            hindi = "महत्वपूर्ण सूचना: ह्यूरिस्टिक जांच हर खतरे को नहीं पकड़ सकती। कोई भी स्वचालित जांच किसी वेबसाइट के 100% सुरक्षित होने की गारंटी नहीं दे सकती।"
        )

        if (trimmed.isBlank() || trimmed.contains(" ")) {
            return UrlAnalysisResult(
                originalInput = rawInput,
                normalizedUrl = trimmed,
                host = "",
                isHttps = false,
                riskScore = 0,
                riskLevel = UrlRiskLevel.INVALID,
                summary = tr(
                    language,
                    hinglish = "Valid URL paste karein (bina spaces ke, jaise https://example.com).",
                    english = "Please enter a valid URL without spaces (for example, https://example.com).",
                    hindi = "कृपया बिना स्पेस के एक मान्य URL दर्ज करें (जैसे https://example.com)।"
                ),
                disclaimer = disclaimerText,
                findings = emptyList()
            )
        }

        val withScheme = if (trimmed.contains("://")) trimmed else "https://$trimmed"
        val uri = runCatching { URI(withScheme) }.getOrNull()
        val scheme = uri?.scheme?.lowercase(Locale.ROOT).orEmpty()
        val host = uri?.host?.lowercase(Locale.ROOT).orEmpty()

        if (uri == null || host.isBlank() || (scheme != "http" && scheme != "https")) {
            return UrlAnalysisResult(
                originalInput = rawInput,
                normalizedUrl = withScheme,
                host = host,
                isHttps = false,
                riskScore = 0,
                riskLevel = UrlRiskLevel.INVALID,
                summary = tr(
                    language,
                    hinglish = "Yeh URL format sahi nahi lag raha. Kripya http:// ya https:// website link check karein.",
                    english = "This does not look like a valid HTTP or HTTPS web URL.",
                    hindi = "यह एक मान्य HTTP या HTTPS वेब URL नहीं लग रहा है।"
                ),
                disclaimer = disclaimerText,
                findings = emptyList()
            )
        }

        val findings = mutableListOf<UrlFinding>()
        var score = 0
        val explicitHttp = trimmed.lowercase(Locale.ROOT).startsWith("http://")
        val isHttps = scheme == "https" && !explicitHttp

        // 1. HTTPS check
        if (!isHttps) {
            score += 30
            findings += UrlFinding(
                title = tr(language, "HTTPS Missing (Unencrypted HTTP)", "No HTTPS Encryption", "HTTPS उपलब्ध नहीं (असुरक्षित HTTP)"),
                detail = tr(
                    language,
                    "Yeh link HTTP use karta hai — ispar bheja gaya data (passwords/OTP) encrypt nahi hota.",
                    "This URL uses plain HTTP. Data sent over HTTP is unencrypted and vulnerable to interception.",
                    "यह लिंक बिना एन्क्रिप्शन वाले HTTP का उपयोग करता है, जिससे डेटा चोरी होने का खतरा रहता है।"
                ),
                isWarning = true
            )
        } else {
            findings += UrlFinding(
                title = tr(language, "HTTPS Transport Present", "HTTPS Encryption Present", "HTTPS एन्क्रिप्शन मौजूद"),
                detail = tr(
                    language,
                    "Connection HTTPS use karta hai, lekin dhyan rahe — phishing sites bhi free SSL/HTTPS certificate le leti hain!",
                    "The URL uses HTTPS. Note: phishing sites can also obtain HTTPS certificates, so HTTPS alone never guarantees legitimacy.",
                    "यह URL HTTPS का उपयोग करता है, लेकिन ध्यान दें कि फ़िशिंग साइटें भी HTTPS प्रमाणपत्र ले सकती हैं।"
                ),
                isWarning = false
            )
        }

        // 2. Raw IP address host check
        if (ipv4Regex.matches(host) || host.contains(":")) {
            score += 45
            findings += UrlFinding(
                title = tr(language, "Raw IP Address Used", "Direct IP Address Host", "डोमेन की जगह IP पता"),
                detail = tr(
                    language,
                    "Trusted websites domain name use karti hain, seedha IP address ($host) aksar suspicious hota hai.",
                    "Legitimate services rarely ask users to log in via a raw IP address ($host).",
                    "वैध वेबसाइटें डोमेन नाम का उपयोग करती हैं; सीधे IP पते ($host) का उपयोग संदिग्ध हो सकता है।"
                ),
                isWarning = true
            )
        }

        // 3. Credential hiding '@' symbol in authority
        val authority = uri.rawAuthority.orEmpty()
        if (authority.contains("@")) {
            score += 50
            findings += UrlFinding(
                title = tr(language, "'@' Symbol Trick Detected", "Deceptive '@' Userinfo Pattern", "भ्रामक '@' चिह्न मिला"),
                detail = tr(
                    language,
                    "URL mein '@' ke pehle wala hissa fake ho sakta hai; browser '@' ke baad wale asli server par le jata hai.",
                    "Attackers put a trusted brand before '@' to mislead users while the browser connects to the host after '@'.",
                    "'@' से पहले का हिस्सा नकली ब्रांड दिखाने के लिए हो सकता है, जबकि ब्राउज़र '@' के बाद वाले सर्वर पर जाता है।"
                ),
                isWarning = true
            )
        }

        // 4. Punycode homograph check
        if (host.contains("xn--")) {
            score += 40
            findings += UrlFinding(
                title = tr(language, "Punycode / Lookalike Domain (xn--)", "Punycode Homograph Indicator", "प्यूनीकोड / मिलता-जुलता डोमेन"),
                detail = tr(
                    language,
                    "Domain mein 'xn--' hai jo Unicode lookalike characters se nakli brand domain banane mein use ho sakta hai.",
                    "This domain uses Punycode (xn--), which can disguise lookalike characters mimicking real brand names.",
                    "इस डोमेन में 'xn--' है, जिसका उपयोग मिलते-जुलते नकली अक्षरों से असली ब्रांड की नकल करने में हो सकता है।"
                ),
                isWarning = true
            )
        }

        // 5. URL Shortener check
        if (shortenerDomains.any { host == it || host.endsWith(".$it") }) {
            score += 25
            findings += UrlFinding(
                title = tr(language, "Shortened URL Detected", "URL Shortener Masks Destination", "शॉर्ट किया गया URL"),
                detail = tr(
                    language,
                    "Short link asli destination domain chhupata hai. Bina verify kiye short links par login ya payment na karein.",
                    "Shortened links hide the final destination URL. Verify the source before opening.",
                    "शॉर्ट लिंक असली वेबसाइट का पता छुपाता है। बिना सत्यापन के इस पर लॉगिन या भुगतान न करें।"
                ),
                isWarning = true
            )
        }

        // 6. Excessive subdomains
        val domainLabels = host.split(".").filter { it.isNotBlank() }
        if (domainLabels.size >= 4 && !ipv4Regex.matches(host)) {
            score += 20
            findings += UrlFinding(
                title = tr(language, "Excessive Subdomains (${domainLabels.size} parts)", "Deep Subdomain Nesting", "अत्यधिक सबडोमेन"),
                detail = tr(
                    language,
                    "Scammers asli brand ka naam subdomain mein daal dete hain (jaise bank.verify.example.xyz) — asli domain aakhri 2 parts hote hain.",
                    "Attackers place trusted names in subdomains (e.g., bank.login.attacker.xyz). Check the main registered domain at the end.",
                    "ठग अक्सर ब्रांड का नाम सबडोमेन में डालते हैं। हमेशा अंत के मुख्य डोमेन की जांच करें।"
                ),
                isWarning = true
            )
        }

        // 7. Suspicious TLD check
        val tld = domainLabels.lastOrNull().orEmpty()
        if (tld in riskyTlds) {
            score += 25
            findings += UrlFinding(
                title = tr(language, "High-Abuse TLD (.$tld)", "Uncommon / High-Abuse TLD (.$tld)", "संदिग्ध डोमेन एक्सटेंशन (.$tld)"),
                detail = tr(
                    language,
                    "'.$tld' domain extension saste ya free phishing campaigns mein zyada dekhne ko milta hai.",
                    "The '.$tld' top-level domain is frequently abused in temporary phishing campaigns.",
                    "'.$tld' एक्सटेंशन का उपयोग अक्सर अस्थायी फ़िशिंग अभियानों में देखा जाता है।"
                ),
                isWarning = true
            )
        }

        // 8. Brand impersonation / phishing keywords in URL
        val lowerFull = withScheme.lowercase(Locale.ROOT)
        val matchedBrand = impersonatedKeywords.firstOrNull { keyword ->
            host.contains(keyword) && host !in officialSafeExamples && !host.endsWith(".$keyword.com") && !host.endsWith(".$keyword.in") && !host.endsWith(".$keyword.org")
        }
        val matchedUrgency = urgencyKeywords.filter { lowerFull.contains(it) }

        if (matchedBrand != null) {
            score += 35
            findings += UrlFinding(
                title = tr(language, "Possible Brand Impersonation ('$matchedBrand')", "Brand Keyword in Non-Official Host", "ब्रांड नाम का संदिग्ध उपयोग ('$matchedBrand')"),
                detail = tr(
                    language,
                    "Host '$host' mein '$matchedBrand' shabd hai, lekin yeh standard official domain pattern se match nahi karta. Dhyan se check karein!",
                    "The host '$host' contains '$matchedBrand' outside a standard official domain pattern. Verify carefully for typosquatting.",
                    "होस्ट '$host' में '$matchedBrand' शब्द है, लेकिन यह आधिकारिक डोमेन पैटर्न से मेल नहीं खाता।"
                ),
                isWarning = true
            )
        }

        if (matchedUrgency.isNotEmpty()) {
            score += 20
            findings += UrlFinding(
                title = tr(language, "Urgency / Phishing Keywords", "Suspicious Action Keywords", "तत्काल / फ़िशिंग शब्द मिले"),
                detail = tr(
                    language,
                    "URL mein '${matchedUrgency.take(3).joinToString(", ")}' jaise shabd hain jo fake KYC/verification scams mein use hote hain.",
                    "URL contains terms like '${matchedUrgency.take(3).joinToString(", ")}' commonly seen in credential harvesting lures.",
                    "URL में '${matchedUrgency.take(3).joinToString(", ")}' जैसे शब्द हैं जो नकली KYC या लॉगिन जाल में इस्तेमाल होते हैं।"
                ),
                isWarning = true
            )
        }

        // 9. Sensitive query params or excessive length
        val rawQuery = uri.rawQuery.orEmpty().lowercase(Locale.ROOT)
        if (sensitiveParamKeys.any { rawQuery.contains(it) }) {
            score += 20
            findings += UrlFinding(
                title = tr(language, "Sensitive Parameters in URL", "Sensitive Query Parameters", "URL में संवेदनशील पैरामीटर"),
                detail = tr(
                    language,
                    "URL query string mein token, redirect, ya password/OTP jaise parameters pass ho rahe hain.",
                    "The query string includes sensitive or open-redirect style parameters.",
                    "URL क्वेरी में पासवर्ड, OTP, टोकन या रीडायरेक्ट जैसे पैरामीटर शामिल हैं।"
                ),
                isWarning = true
            )
        }

        if (withScheme.length > 120) {
            score += 10
            findings += UrlFinding(
                title = tr(language, "Unusually Long URL (${withScheme.length} chars)", "Unusually Long URL", "असामान्य रूप से लंबा URL"),
                detail = tr(
                    language,
                    "Lambe URLs mein asli domain ko user ki screen se chhupaya ja sakta hai.",
                    "Long URLs can obscure the true destination host on smaller mobile screens.",
                    "बहुत लंबे URL मोबाइल स्क्रीन पर असली डोमेन को छुपा सकते हैं।"
                ),
                isWarning = true
            )
        }

        if (findings.none { it.isWarning }) {
            findings += UrlFinding(
                title = tr(language, "No Obvious Heuristic Red Flags", "No Common Heuristic Red Flags Found", "कोई सामान्य संदिग्ध पैटर्न नहीं मिला"),
                detail = tr(
                    language,
                    "Basic pattern check mein koi obvious scam indicator nahi mila, phir bhi hamesha official source confirm karein.",
                    "Basic pattern checks did not spot obvious phishing markers, though new or sophisticated threats may still exist.",
                    "बुनियादी पैटर्न जांच में कोई स्पष्ट संकेत नहीं मिला, फिर भी हमेशा आधिकारिक स्रोत की पुष्टि करें।"
                ),
                isWarning = false
            )
        }

        val cappedScore = score.coerceIn(0, 100)
        val riskLevel = when {
            cappedScore >= 45 -> UrlRiskLevel.HIGH_SUSPICIOUS_INDICATORS
            cappedScore >= 20 -> UrlRiskLevel.CAUTION
            else -> UrlRiskLevel.LOW_HEURISTIC_RISK
        }

        val summary = when (riskLevel) {
            UrlRiskLevel.HIGH_SUSPICIOUS_INDICATORS -> tr(
                language,
                "High Suspicious Indicators: Is link mein multiple phishing/scam signals mile hain. Open karne ya credentials dalne se bachein.",
                "High Suspicious Indicators: Multiple phishing or spoofing signals detected. Avoid entering credentials or payment details.",
                "उच्च संदिग्ध संकेत: इस लिंक में कई फ़िशिंग संकेत मिले हैं। लॉगिन या भुगतान जानकारी दर्ज न करें।"
            )
            UrlRiskLevel.CAUTION -> tr(
                language,
                "Caution Advised: Kuch unusual patterns mile hain. Aage badhne se pehle sender aur domain verify karein.",
                "Caution Advised: Some unusual URL patterns were detected. Independently verify the sender and domain before proceeding.",
                "सावधानी आवश्यक: कुछ असामान्य पैटर्न मिले हैं। आगे बढ़ने से पहले भेजने वाले और डोमेन को सत्यापित करें।"
            )
            UrlRiskLevel.LOW_HEURISTIC_RISK -> tr(
                language,
                "Low Heuristic Risk (Not Guaranteed Safe): Common URL scam patterns nahi mile, lekin hamesha satark rahein.",
                "Low Heuristic Risk (Not Guaranteed Safe): No common heuristic red flags matched, but always stay vigilant.",
                "कम ह्यूरिस्टिक जोखिम (सुरक्षा की गारंटी नहीं): सामान्य संदिग्ध पैटर्न नहीं मिले, लेकिन हमेशा सतर्क रहें।"
            )
            UrlRiskLevel.INVALID -> ""
        }

        return UrlAnalysisResult(
            originalInput = rawInput,
            normalizedUrl = withScheme,
            host = host,
            isHttps = isHttps,
            riskScore = cappedScore,
            riskLevel = riskLevel,
            summary = summary,
            disclaimer = disclaimerText,
            findings = findings
        )
    }
}
