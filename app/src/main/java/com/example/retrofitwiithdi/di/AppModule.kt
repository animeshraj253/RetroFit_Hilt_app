package com.example.retrofitwiithdi.di

import com.example.retrofitwiithdi.api.PostApiService
import com.example.retrofitwiithdi.utils.PostRepo
import com.google.gson.GsonBuilder
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule  {

     @Provides
     @Singleton
     fun provideRetrofit(): Retrofit {
         return Retrofit.Builder()
             .baseUrl("https://jsonplaceholder.typicode.com")
             .addConverterFactory(GsonConverterFactory.create(GsonBuilder().create()))
             .build()
     }

    @Provides
    @Singleton
    fun providePostApiService (retrofit : Retrofit) : PostApiService{
        return retrofit.create(PostApiService::class.java)
    }

    @Provides
    @Singleton
    fun providePostRepo(apiService : PostApiService) : PostRepo{
        return PostRepo(apiService)
    }

}