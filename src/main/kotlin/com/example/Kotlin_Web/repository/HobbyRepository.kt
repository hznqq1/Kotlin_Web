package com.example.Kotlin_Web.repository

import com.example.Kotlin_Web.model.Hobby
import org.springframework.data.jpa.repository.JpaRepository

interface HobbyRepository : JpaRepository<Hobby, Long> {
    fun findByTitle(title: String): Hobby?
}