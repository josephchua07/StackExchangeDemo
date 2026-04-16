package com.example.stackexchangedemo.di

import com.example.stackexchangedemo.data.remote.ApiConstants
import com.example.stackexchangedemo.data.remote.StackExchangeApi
import com.example.stackexchangedemo.data.repository.UserRepositoryImpl
import com.example.stackexchangedemo.domain.model.User
import com.example.stackexchangedemo.domain.repository.UserRepository
import com.example.stackexchangedemo.presentation.search.SearchViewModel
import com.example.stackexchangedemo.presentation.userdetail.UserDetailViewModel
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

val appModule = module {

    // Network
    single {
        HttpLoggingInterceptor().apply { level = HttpLoggingInterceptor.Level.BODY }
    }

    single {
        OkHttpClient.Builder()
            .addInterceptor(get<HttpLoggingInterceptor>())
            .build()
    }

    single {
        Retrofit.Builder()
            .baseUrl(ApiConstants.BASE_URL)
            .client(get())
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    single<StackExchangeApi> { get<Retrofit>().create(StackExchangeApi::class.java) }

    // Repository
    single<UserRepository> { UserRepositoryImpl(get()) }

    // ViewModels
    viewModel { SearchViewModel(get()) }
    viewModel { params -> UserDetailViewModel(params.get<User>()) }
}