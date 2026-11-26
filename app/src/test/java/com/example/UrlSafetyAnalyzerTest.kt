package com.example

import com.example.core.AppLanguage
import com.example.core.UrlRiskLevel
import com.example.core.UrlSafetyAnalyzer
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class UrlSafetyAnalyzerTest {

    @Test
    fun `detects phishing indicators on suspicious http url`() {
        val result = UrlSafetyAnalyzer.analyze(
            "http://sbi-kyc-update.verify-login.xyz/otp?token=123",
            AppLanguage.ENGLISH
        )
        assertFalse(result.isHttps)
        assertEquals(UrlRiskLevel.HIGH_SUSPICIOUS_INDICATORS, result.riskLevel)
        assertTrue(result.disclaimer.contains("cannot detect every threat"))
    }

    @Test
    fun `detects deceptive at symbol trick`() {
        val result = UrlSafetyAnalyzer.analyze(
            "https://google.com@evil-login.tk/auth",
            AppLanguage.HINGLISH
        )
        assertEquals(UrlRiskLevel.HIGH_SUSPICIOUS_INDICATORS, result.riskLevel)
        assertTrue(result.findings.any { it.title.contains("@") })
    }

    @Test
    fun `official https site shows low heuristic risk with disclaimer`() {
        val result = UrlSafetyAnalyzer.analyze(
            "https://cybercrime.gov.in",
            AppLanguage.ENGLISH
        )
        assertTrue(result.isHttps)
        assertEquals(UrlRiskLevel.LOW_HEURISTIC_RISK, result.riskLevel)
        assertTrue(result.summary.contains("Not Guaranteed Safe"))
    }
}
