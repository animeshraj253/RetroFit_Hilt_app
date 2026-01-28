package com.example.retrofitwiithdi.utils

import com.example.retrofitwiithdi.api.PostApiService
import com.example.retrofitwiithdi.model.PostItems
import javax.inject.Inject

class PostRepo @Inject constructor ( private val apiService : PostApiService) {


    suspend fun getPostFromRepo() = apiService.getPosts()

//    // samework as above function
//    suspend fun getPostFromRepo2() : List<PostItems>{
//        return apiService.getPosts()
//    }
}