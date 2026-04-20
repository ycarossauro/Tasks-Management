package com.example.managementtasks.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.example.managementtasks.domain.useCase.GetTasksUseCase

class TaskViewModel (
    private val getTaskUseCase: GetTasksUseCase
) : ViewModel()