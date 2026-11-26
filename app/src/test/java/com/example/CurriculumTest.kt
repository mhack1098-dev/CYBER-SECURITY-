package com.example

import com.example.core.AppLanguage
import com.example.data.content.AcademyCurriculum
import com.example.data.content.LabDifficulty
import com.example.data.content.ScamAndLabCurriculum
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class CurriculumTest {

    @Test
    fun `academy has all nine required ethical hacking modules`() {
        val modules = AcademyCurriculum.getModules(AppLanguage.HINGLISH)
        assertEquals(9, modules.size)
        assertTrue(modules.all { it.quiz.options.size >= 3 })
    }

    @Test
    fun `practice lab covers beginner intermediate and advanced levels`() {
        val challenges = ScamAndLabCurriculum.getPracticeChallenges(AppLanguage.ENGLISH)
        assertTrue(challenges.any { it.difficulty == LabDifficulty.BEGINNER })
        assertTrue(challenges.any { it.difficulty == LabDifficulty.INTERMEDIATE })
        assertTrue(challenges.any { it.difficulty == LabDifficulty.ADVANCED })
        assertTrue(challenges.all { it.hint.isNotBlank() && it.explanation.isNotBlank() })
    }

    @Test
    fun `scam awareness covers phishing fake login and payment scams`() {
        val topics = ScamAndLabCurriculum.getScamTopics(AppLanguage.HINDI)
        val ids = topics.map { it.id }.toSet()
        assertTrue("phishing" in ids)
        assertTrue("fake_login" in ids)
        assertTrue("payment_scams" in ids)
    }
}
