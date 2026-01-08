package com.example.threadsandprocesses.domain

import com.example.threadsandprocesses.data.TasksRepository
import com.example.threadsandprocesses.data.model.TaskEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

interface GetTaskUseCase {
     operator fun invoke():
             Flow<List<TaskEntity>>
}

class GetTaskUseCaseImpl @Inject constructor(
    private val repository: TasksRepository
): GetTaskUseCase{
    override fun invoke(): Flow<List<TaskEntity>> =
        repository.getTasks()
}