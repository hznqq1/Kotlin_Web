package com.example.Kotlin_Web.service

import com.example.Kotlin_Web.model.Hobby
import com.example.Kotlin_Web.model.Student
import com.example.Kotlin_Web.repository.HobbyRepository
import com.example.Kotlin_Web.repository.StudentRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional
class StudentService(
    private val studentRepository: StudentRepository,
    private val hobbyRepository: HobbyRepository
) {
    fun saveStudentWithHobbies(studentName: String, hobbyTitles: List<String>): Student {
        val hobbies = hobbyTitles.map { title ->
            hobbyRepository.findByTitle(title) ?: hobbyRepository.save(Hobby(title = title))
        }.toSet().toList()

        val student = Student(name = studentName, hobbies = hobbies)
        return studentRepository.save(student)
    }

    fun findAllStudents(): List<Student> = studentRepository.findAll()

    fun findFilteredStudents(name: String?, hobby: String?): List<Student> =
        studentRepository.findByFilters(name, hobby)
}