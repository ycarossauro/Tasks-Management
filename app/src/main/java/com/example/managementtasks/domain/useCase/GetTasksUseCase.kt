package com.example.managementtasks.domain.useCase

import com.example.managementtasks.domain.repository.TaskRepository

// perguntar pq essa classe é criada assim
class GetTasksUseCase (
    private val repository: TaskRepository
) {
    suspend operator fun invoke() = repository.getTasks()
}
