package com.example.retrofitwiithdi.utils

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.retrofitwiithdi.model.PostItems
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PostViewModel @Inject constructor( val repo : PostRepo): ViewModel() {

    val post = MutableLiveData<List<PostItems>>()

    fun getPostFromViewModel(){
        viewModelScope.launch {
            try {
                val data = repo.getPostFromRepo()
                post.postValue(data)
            }catch (e : Exception){
                post.postValue(emptyList())
                Log.e("Taggy" , "ViewModel ${e.message}")
            }
        }
    }

}