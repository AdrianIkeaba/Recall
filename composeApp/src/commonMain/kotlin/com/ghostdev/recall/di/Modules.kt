package com.ghostdev.recall.di


import com.ghostdev.recall.data.network.HttpClientFactory
import com.ghostdev.recall.data.repositories.AuthRepositoryImpl
import com.ghostdev.recall.domain.repositories.AuthRepository
import com.ghostdev.recall.ui.viewmodels.AuthViewmodel
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.realtime.Realtime
import io.github.jan.supabase.storage.Storage
import io.github.jan.supabase.functions.Functions
import org.koin.core.module.Module
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

expect val platformModules: Module

val sharedModules = module {
    single { HttpClientFactory.create(get()) }
    single {
        createSupabaseClient(
            supabaseUrl = "https://ngxmsgthslltnwhnlniy.supabase.co",
            supabaseKey = "sb_publishable_qzzBrLGhtlsA-w1ePkb4cw_-OciBW4t"
        ) {
            install(Auth)
            install(Postgrest)
            install(Storage)
            install(Functions)
            install(Realtime)
        }
    }
    single<AuthRepository> { AuthRepositoryImpl(get()) }
    viewModelOf(::AuthViewmodel)
}