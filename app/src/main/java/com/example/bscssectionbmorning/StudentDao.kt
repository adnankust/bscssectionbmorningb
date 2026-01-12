package com.example.bscssectionbmorning

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query


@Dao
interface StudentDao {
    @Insert
    suspend fun insert ( student: Student)

    @Query("SELECT * from student_table")
    suspend fun getAllStudents(): List<Student>
}