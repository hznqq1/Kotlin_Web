package com.example.Kotlin_Web.model

import jakarta.persistence.*

@Entity
@Table(name = "hobbies")
data class Hobby(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @Column(nullable = false, unique = true)
    val title: String
)