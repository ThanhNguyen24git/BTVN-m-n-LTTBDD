package com.example.btvn04

import com.example.btvn04.Book

data class Student(
    val studentId: String,
    val name: String,
    val borrowedBooks: MutableList<Book> = mutableListOf()
)