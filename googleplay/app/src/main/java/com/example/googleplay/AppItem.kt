package com.example.googleplay

data class AppItem(
    val id: String,
    val name: String,
    val categories: List<String>,
    val rating: Double,
    val size: String,
    val type: String
)