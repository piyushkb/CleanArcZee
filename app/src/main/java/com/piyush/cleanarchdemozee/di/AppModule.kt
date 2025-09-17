package com.piyush.cleanarchdemozee.di

import ApiService
import androidx.room.Room
import com.piyush.cleanarchdemozee.presentation.home.HomeViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module
import com.piyush.data.local.AppDatabase
import com.piyush.data.repository.ProductRepositoryImpl
import com.piyush.domain.repository.ProductRepository
import com.piyush.domain.usecase.GetProductsUseCase
import com.piyush.domain.usecase.RefreshProductsUseCase
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

val appModule = module {
    // Room
    single {
        Room.databaseBuilder(get(), AppDatabase::class.java, "app_db")
            .fallbackToDestructiveMigration(false)
            .build()
    }
    single { get<AppDatabase>().productDao() }

    // Retrofit
    single<ApiService> {
        Retrofit.Builder()
            .baseUrl("https://fakestoreapi.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }

    // Repository
    single<ProductRepository> { ProductRepositoryImpl(get(), get()) }


    // Use cases
    factory { GetProductsUseCase(get()) }
    factory { RefreshProductsUseCase(get()) }

    // ViewModel
    viewModel { HomeViewModel(get(), get()) }
}
