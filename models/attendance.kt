package com.example.attendify.model

data class Attendance(
    override val id: String,
    val studentId: String,
    val courseId: String,
    val date: String,
    val status: AttendanceStatus
) : Identifiable
