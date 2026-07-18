package com.example.ladob.model

import kotlinx.serialization.Serializable
import java.util.UUID

@Serializable
data class user(
    val id: String,
    val username: String
)