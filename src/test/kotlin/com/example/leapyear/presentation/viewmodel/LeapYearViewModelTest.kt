package com.example.leapyear.presentation.viewmodel

import com.example.leapyear.data.datasource.ConsoleYearDataSource
import com.example.leapyear.data.repository.YearRepositoryImpl
import com.example.leapyear.domain.usecase.IsLeapYearUseCase
import com.example.leapyear.presentation.state.LeapYearUiState
import kotlin.test.Test
import kotlin.test.assertEquals

class LeapYearViewModelTest {
    private fun stateFor(input: String?): LeapYearUiState {
        val dataSource = ConsoleYearDataSource(prompt = "", inputReader = { input })
        return LeapYearViewModel(YearRepositoryImpl(dataSource), IsLeapYearUseCase()).evaluateFavoriteYear()
    }

    @Test
    fun `typed year reaches the ui state`() {
        assertEquals(LeapYearUiState.Success(2024, true), stateFor(" 2024 "))
        assertEquals(LeapYearUiState.Success(2023, false), stateFor("2023"))
    }

    @Test
    fun `invalid input becomes an error state`() {
        assertEquals(LeapYearUiState.Error("Invalid input"), stateFor("abc"))
        assertEquals(LeapYearUiState.Error("Invalid input"), stateFor(null))
        assertEquals(LeapYearUiState.Error("Year must be a positive number"), stateFor("-5"))
    }
}
