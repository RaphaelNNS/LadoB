package com.example.ladob.model

import java.util.UUID
import kotlinx.serialization.Serializable


@Serializable
data class SongCollection(
    val id: String,
    val title: String,
    val review: String,
    val gradle: Int
)