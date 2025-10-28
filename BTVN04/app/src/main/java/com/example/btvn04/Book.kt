package com.example.btvn04

data class Book(
    val bookId: String,
    val title: String,
    val author: String,
    var isAvailable: Boolean = true // Trạng thái: True nếu có sẵn để mượn
)