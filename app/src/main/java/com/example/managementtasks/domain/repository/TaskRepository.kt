package com.example.managementtasks.domain.repository

import com.example.managementtasks.domain.model.Task

interface TaskRepository {
    suspend fun  getTasks(): List<Task>
}
