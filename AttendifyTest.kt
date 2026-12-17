package com.example.attendify

import com.example.attendify.factory.AttendanceFactory
import com.example.attendify.factory.CreateAttendanceResult
import com.example.attendify.model.*
import com.example.attendify.query.AttendanceQueries
import com.example.attendify.validator.AttendanceValidator
import org.junit.Assert.*
import org.junit.Test

class AttendifyTest {

    private val student = Student(
        id = "S001",
        nim = "240605110215",
        name = "Herlinda Agustina",
        major = "Teknik Informatika"
    )

    private val course = Course(
        id = "MK001",
        courseCode = "IF101",
        courseName = "Pemrograman Mobile",
        lecturer = "Dosen Informatika",
        credits = 3
    )

    private val attendances = listOf(
        Attendance("A001", "S001", "MK001", "2026-12-01", AttendanceStatus.HADIR),
        Attendance("A002", "S001", "MK001", "2026-12-02", AttendanceStatus.IZIN),
        Attendance("A003", "S002", "MK001", "2026-12-03", AttendanceStatus.ALPHA)
    )

    @Test
    fun studentValidationShouldPass() {
        assertTrue(AttendanceValidator.validateStudent(student).isEmpty())
    }

    @Test
    fun courseValidationShouldPass() {
        assertTrue(AttendanceValidator.validateCourse(course).isEmpty())
    }

    @Test
    fun attendanceFactoryShouldCreateValidAttendance() {
        val result = AttendanceFactory.create(
            "A004", "S001", "MK001",
            "2026-12-04", AttendanceStatus.HADIR
        )

        assertTrue(result is CreateAttendanceResult.Success)
    }

    @Test
    fun attendanceQueryShouldFindStudentRecords() {
        val result = AttendanceQueries.findByStudentId(attendances, "S001")
        assertEquals(2, result.size)
    }

    @Test
    fun attendanceQueryShouldFindRecordsByStatus() {
        val result = AttendanceQueries.findByStatus(
            attendances, AttendanceStatus.HADIR
        )
        assertEquals(1, result.size)
    }

    @Test
    fun attendanceStatusShouldBeChangeable() {
        val original = attendances[0]
        val updated = original.copy(status = AttendanceStatus.SAKIT)

        assertEquals(AttendanceStatus.HADIR, original.status)
        assertEquals(AttendanceStatus.SAKIT, updated.status)
    }
}
