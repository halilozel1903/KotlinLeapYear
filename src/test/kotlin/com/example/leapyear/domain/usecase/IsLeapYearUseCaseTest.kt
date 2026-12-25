package com.example.leapyear.domain.usecase

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class IsLeapYearUseCaseTest {
    private val useCase = IsLeapYearUseCase()

    @Test
    fun `returns true for leap years`() {
        listOf(4, 1600, 2000, 2016, 2020, 2024).forEach { year ->
            assertEquals(Result.success(true), useCase(year), "year $year")
        }
    }

    @Test
    fun `returns false for other years`() {
        listOf(1, 1700, 1900, 2019, 2021, 2023).forEach { year ->
            assertEquals(Result.success(false), useCase(year), "year $year")
        }
    }

    @Test
    fun `returns a failure for invalid years`() {
        assertTrue(useCase(0).isFailure)
        assertTrue(useCase(-5).isFailure)
    }
}
