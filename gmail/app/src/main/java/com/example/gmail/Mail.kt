package com.example.gmail

data class Mail(
    val id: String,
    val sender: String,
    val senderInitial: String,
    val time: String,
    val subject: String,
    val preview: String,
    var isRead: Boolean = false
)