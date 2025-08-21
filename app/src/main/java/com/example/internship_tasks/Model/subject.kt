package com.example.internship_tasks.Model

class Student(
    val sub1Score: Int,
    val sub2Score: Int,
    val sub3Score: Int
) {
    fun average(): Double{
        return (sub1Score + sub2Score + sub3Score) / 3.0    }

    fun isPass(): Boolean {
        return average() >= 40
    }
}
