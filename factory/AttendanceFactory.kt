package com.example.attendify.factory

import com.example.attendify.model.Attendance
import com.example.attendify.model.AttendanceStatus
import com.example.attendify.validator.AttendanceValidator

sealed interface CreateAttendanceResult {
    data class Success(val attendance: Attendance) : CreateAttendanceResult
    data class Failure(val errors: List<String>) : CreateAttendanceResult
}

object AttendanceFactory {

    fun create(
        id: String,
        studentId: String,
        courseId: String,
        date: String,
        status: AttendanceStatus
    ): CreateAttendanceResult {

        val attendance = Attendance(
            id = id.trim(),
            studentId = studentId.trim(),
            courseId = courseId.trim(),
            date = date.trim(),
            status = status
        )

        val errors = AttendanceValidator.validateAttendance(attendance)

        return if (errors.isEmpty()) {
            CreateAttendanceResult.Success(attendance)
        } else {
            CreateAttendanceResult.Failure(errors)
        }
    }
}
