package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

    @Test
    fun `read app name and developer credit from resources`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        assertEquals("Cyber Suraksha", context.getString(R.string.app_name))
        assertEquals("APP DEVELOPER", context.getString(R.string.developer_credit_label))
        assertEquals("NAME : UBAID BHAI", context.getString(R.string.developer_credit_name))
    }
}
