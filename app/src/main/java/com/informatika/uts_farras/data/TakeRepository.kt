package com.informatika.uts_farras.data

import androidx.lifecycle.LiveData

class TaskRepository(private val dao: TaskDao) {
    val allTasks: LiveData<List<Task>> = dao.getAllTasks()

    suspend fun insert(task: Task): Long = dao.insert(task)
    suspend fun update(task: Task) = dao.update(task)
    suspend fun delete(task: Task) = dao.delete(task)
    suspend fun getById(id: Long): Task? = dao.getById(id)
}
