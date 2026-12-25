package com.example.leapyear.domain.model

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class YearTest {
    @Test
    fun `keeps the given value`() {
        assertEquals(2024, Year(2024).value)
    }

    @Test
    fun `years divisible by 4 are leap years`() {
        assertTrue(Year(2024).isLeapYear())
        assertFalse(Year(2023).isLeapYear())
    }

    @Test
    fun `century years are leap years only when divisible by 400`() {
        assertTrue(Year(2000).isLeapYear())
        assertFalse(Year(1900).isLeapYear())
    }

    @Test
    fun `rejects zero and negative years`() {
        assertFailsWith<IllegalArgumentException> { Year(0) }
        assertFailsWith<IllegalArgumentException> { Year(-1) }
    }
}
