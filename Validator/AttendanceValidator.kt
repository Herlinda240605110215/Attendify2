package com.example.attendify.validator

import com.example.attendify.model.Attendance
import com.example.attendify.model.Student
import com.example.attendify.model.Course

object AttendanceValidator {

    fun validateStudent(student: Student): List<String> {
        val errors = mutableListOf<String>()

        if (student.id.isBlank()) {
            errors.add("ID mahasiswa tidak boleh kosong")
        }

        if (student.nim.isBlank()) {
            errors.add("NIM mahasiswa tidak boleh kosong")
        }

        if (student.name.trim().length < 3) {
            errors.add("Nama mahasiswa minimal 3 karakter")
        }

        if (student.major.isBlank()) {
            errors.add("Program studi tidak boleh kosong")
        }

        return errors
    }

    fun validateCourse(course: Course): List<String> {
        val errors = mutableListOf<String>()

        if (course.id.isBlank()) {
            errors.add("ID mata kuliah tidak boleh kosong")
        }

        if (course.courseCode.isBlank()) {
            errors.add("Kode mata kuliah tidak boleh kosong")
        }

        if (course.courseName.isBlank()) {
            errors.add("Nama mata kuliah tidak boleh kosong")
        }

        if (course.lecturer.isBlank()) {
            errors.add("Nama dosen tidak boleh kosong")
        }

        if (course.credits !in 1..6) {
            errors.add("SKS harus berada antara 1 sampai 6")
        }

        return errors
    }

    fun validateAttendance(attendance: Attendance): List<String> {
        val errors = mutableListOf<String>()

        if (attendance.id.isBlank()) {
            errors.add("ID presensi tidak boleh kosong")
        }

        if (attendance.studentId.isBlank()) {
            errors.add("ID mahasiswa tidak boleh kosong")
        }

        if (attendance.courseId.isBlank()) {
            errors.add("ID mata kuliah tidak boleh kosong")
        }

        if (attendance.date.isBlank()) {
            errors.add("Tanggal presensi tidak boleh kosong")
        }

        return errors
    }
}
