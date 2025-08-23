package com.example.composition.domain.entity

data class Question (
    val sum: Int,
    val visibleNum:Int,
    val options: List<Int>
)