package com.example.attendify.model

data class Course(
    override val id: String,
    val courseCode: String,
    val courseName: String,
    val lecturer: String,
    val credits: Int
) : Identifiable
