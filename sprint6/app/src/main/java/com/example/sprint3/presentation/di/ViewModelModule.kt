package com.example.sprint3.presentation.di

import com.example.sprint3.presentation.SearchViewModel
import com.example.sprint3.presentation.TrackViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val viewModelModule = module {
    viewModel { SearchViewModel(get()) }
    viewModel { parameters -> TrackViewModel(get(), parameters.get<Long>()) }
}
