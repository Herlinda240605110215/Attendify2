package com.example.attendify.model

data class Student(
    override val id: String,
    val nim: String,
    val name: String,
    val major: String
) : Identifiable
