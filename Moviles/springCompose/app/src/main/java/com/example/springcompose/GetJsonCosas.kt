package com.example.springcompose

import jakarta.inject.Inject

class GetJsonCosas @Inject constructor(
    private val json: JsonPlaceHolderRepository
){
    suspend operator fun invoke() = json.getPosts()
}