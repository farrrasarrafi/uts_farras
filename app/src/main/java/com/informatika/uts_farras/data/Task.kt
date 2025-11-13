package com.informatika.uts_farras.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tasks")
data class Task(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    var title: String,
    var description: String? = null,
    var priority: Int = 0, // 0 = Low, 1 = Medium, 2 = High
    var deadline: Long? = null, // epoch millis, optional
    var isDone: Boolean = false
)
