package com.example.Kotlin_Web.controller

import com.example.Kotlin_Web.model.Student
import com.example.Kotlin_Web.model.Hobby
import com.example.Kotlin_Web.service.StudentService
import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestParam

@Controller
class StudentController(private val studentService: StudentService) {

    @GetMapping("/")
    fun showPage(
        model: Model,
        @RequestParam(required = false) name: String?,
        @RequestParam(required = false) hobby: String?
    ): String {
        val filteredStudents = studentService.findFilteredStudents(name, hobby)
        model.addAttribute("students", filteredStudents)
        model.addAttribute("allHobbies", getAllHobbyTitles())
        return "index"
    }

    @PostMapping("/add")
    fun addStudent(
        @RequestParam name: String,
        @RequestParam hobbies: List<String>
    ): String {
        studentService.saveStudentWithHobbies(name, hobbies.filter { it.isNotBlank() })
        return "redirect:/"
    }

    private fun getAllHobbyTitles(): List<String> {
        return studentService.findAllStudents()
            .flatMap { it.hobbies }
            .map { it.title }
            .distinct()
    }
}