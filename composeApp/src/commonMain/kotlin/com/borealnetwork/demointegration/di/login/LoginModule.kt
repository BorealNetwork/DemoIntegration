package com.borealnetwork.demointegration.di.login

import com.borealnetwork.demointegration.viewmodel.LoginViewModel
import com.borealnetwork.kmmuicore.viewModelDefinition
import org.koin.dsl.module

val loginViewModelModule = module {
    viewModelDefinition {
        LoginViewModel()
    }
}