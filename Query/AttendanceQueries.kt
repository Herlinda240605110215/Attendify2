package com.example.attendify.query

import com.example.attendify.model.Attendance
import com.example.attendify.model.AttendanceStatus

object AttendanceQueries {

    fun findByStudentId(
        attendances: List<Attendance>,
        studentId: String
    ): List<Attendance> {
        return attendances.filter {
            it.studentId == studentId
        }
    }

    fun findByCourseId(
        attendances: List<Attendance>,
        courseId: String
    ): List<Attendance> {
        return attendances.filter {
            it.courseId == courseId
        }
    }

    fun findByStatus(
        attendances: List<Attendance>,
        status: AttendanceStatus
    ): List<Attendance> {
        return attendances.filter {
            it.status == status
        }
    }

    fun countByStatus(
        attendances: List<Attendance>,
        status: AttendanceStatus
    ): Int {
        return attendances.count {
            it.status == status
        }
    }
}
