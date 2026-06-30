package com.example.androidhistoryechoes.model

import kotlinx.serialization.InternalSerializationApi
import kotlinx.serialization.Serializable

@OptIn(InternalSerializationApi::class)
@Serializable
data class HistoryEchoesDetail(
    val code: Int,
    val `data`: DataX,
    val message: String,
    val request_id: String,
    val success: Boolean,
    val time: Int,
    val usage: Int
)