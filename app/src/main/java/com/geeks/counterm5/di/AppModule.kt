package com.geeks.counterm5.di

import com.geeks.counterm5.data.data_source.CountDataSource
import com.geeks.counterm5.data.repository.CountRepositoryImpl
import com.geeks.counterm5.domain.usecase.CountUseCase

object AppModule {

    private val dataSource by lazy { CountDataSource() }
    private val repository by lazy { CountRepositoryImpl(dataSource) }

    val countUseCase by lazy {
        CountUseCase(repository)
    }
}
