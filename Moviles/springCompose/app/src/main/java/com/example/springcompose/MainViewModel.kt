package com.example.springcompose

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val jsonCosas: GetJsonCosas,
    ): ViewModel() {

    private val _posts = MutableLiveData<List<Cosa>>()
    val posts: LiveData<List<Cosa>> = _posts

    init {
        cargarPosts()
    }

    fun cargarPosts()
    {
        viewModelScope.launch {
            val posts = jsonCosas.invoke()

            posts.onSuccess { posts ->
                Log.i("OSCARRRR","cargado "+posts.size)
            }.onFailure {
                Log.i("OSCARRRR","cargado ${it.message}")
            }
            if (posts.isSuccess)
            {
                Log.i("OSCARRRR","cargado "+posts.getOrNull()?.size)
            }
            else{
                Log.i("OSCARRRR","error ")

            }
        }
    }
}