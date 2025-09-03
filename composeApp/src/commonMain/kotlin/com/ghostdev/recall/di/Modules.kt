package com.ghostdev.recall.di

import com.ghostdev.recall.data.network.HttpClientFactory
import com.ghostdev.recall.data.repositories.AuthRepositoryImpl
import com.ghostdev.recall.domain.repositories.AuthRepository
import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

expect val platformModule: Module
val sharedModule = module{
    single { HttpClientFactory.create(get()) }
    singleOf(::AuthRepositoryImpl).bind<AuthRepository>()
}