package com.example.androidhistoryechoes.model

import kotlinx.serialization.InternalSerializationApi
import kotlinx.serialization.Serializable

@OptIn(InternalSerializationApi::class)
@Serializable
data class DataX(
    val content: String,
    val date: String,
    val day: Int,
    val desc: String,
    val id: String,
    val month: Int,
    val monthday: String,
    val title: String,
    val year: Int
)