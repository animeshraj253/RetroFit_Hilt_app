package com.example.retrofitwiithdi.api

import com.example.retrofitwiithdi.model.PostItems
import retrofit2.http.GET

interface PostApiService  {
     @GET("/posts")
     suspend fun getPosts() : List<PostItems>
}