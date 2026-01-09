package com.geeks.counterm5.domain.usecase

import com.geeks.counterm5.domain.repository.CountRepository

class CountUseCase(
    private val repository: CountRepository
) {
    fun increment() = repository.increment()
    fun decrement() = repository.decrement()
    fun reset() = repository.reset()
    fun getCount() = repository.getCount()
}
