package com.geeks.counterm5.presentation

import androidx.lifecycle.ViewModel
import com.geeks.counterm5.domain.usecase.CountUseCase

class CounterViewModel(
    private val useCase: CountUseCase
) : ViewModel() {

    fun getCount() = useCase.getCount()

    fun increment() = useCase.increment()

    fun decrement() = useCase.decrement()

    fun reset() = useCase.reset()
}
