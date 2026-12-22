package com.example.practicahilt22n.data.modelo

import android.text.BoringLayout

data class Post(
    val body: String,
    val id: Int,
    val title: String,
    val userId: Int,
    val miedo: Boolean,
)

fun com.example.practicahilt22n.domain.model.Post.toModelData() : Post
 = Post(
        this.body,
        id = this.id.toInt(),
        title = this.title,
        userId = this.userId.toInt(),
        miedo = true,
    )


fun Post.toModel() : com.example.practicahilt22n.domain.model.Post
 =
    com.example.practicahilt22n.domain.model.Post(
        id = this.id.toString(),
        userId = this.userId.toString(),
        title = this.title,
        body = this.body,
    )