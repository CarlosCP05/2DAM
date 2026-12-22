package com.example.practicahilt22n.domain.useCases

import com.example.practicahilt22n.data.repositories.JsonPlaceHolderRepository
import jakarta.inject.Inject

class GetJsonUseCase @Inject constructor(
    private val json: JsonPlaceHolderRepository
) {
    suspend operator fun invoke() = json.getPosts()
}