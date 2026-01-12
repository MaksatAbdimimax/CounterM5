package com.geeks.counterm5.di

import com.geeks.counterm5.data.data_source.CountDataSource
import com.geeks.counterm5.data.repository.CountRepositoryImpl
import com.geeks.counterm5.domain.repository.CountRepository
import com.geeks.counterm5.domain.usecase.CountUseCase
import com.geeks.counterm5.presentation.CounterViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val appModule = module {

    single { CountDataSource() }

    single<CountRepository> {
        CountRepositoryImpl(get())
    }

    single {
        CountUseCase(get())
    }

    viewModel {
        CounterViewModel(get())
    }
}
