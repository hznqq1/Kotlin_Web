package com.example.Kotlin_Web.repository

import com.example.Kotlin_Web.model.Student
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param

interface StudentRepository : JpaRepository<Student, Long> {
    @Query("SELECT s FROM Student s JOIN s.hobbies h WHERE (:name IS NULL OR s.name LIKE %:name%) AND (:hobbyTitle IS NULL OR h.title = :hobbyTitle)")
    fun findByFilters(@Param("name") name: String?, @Param("hobbyTitle") hobbyTitle: String?): List<Student>
}