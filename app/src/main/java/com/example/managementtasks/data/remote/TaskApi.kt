package com.example.managementtasks.data.remote

import retrofit2.http.GET

interface TaskApi {
    @GET("todos")
    suspend fun getTasks(): List<TaskResponse>
}