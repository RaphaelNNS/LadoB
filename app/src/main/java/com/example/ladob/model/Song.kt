package com.example.ladob.model

import kotlinx.serialization.Contextual
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import java.util.UUID

@Serializable
data class Song(
    @Contextual
    val id: String,
    val title: String,
    val review: String,
    val gradle: Int
)