package com.example.threadsandprocesses.domain

import com.example.threadsandprocesses.data.TasksRepository
import com.example.threadsandprocesses.data.model.TaskEntity
import com.example.threadsandprocesses.data.model.TaskState
import javax.inject.Inject

interface UpdateTaskStateUseCase {
    suspend operator fun invoke(
        task: TaskEntity,
        taskState: TaskState
    )
}

class UpdateTaskUseCaseImpl @Inject constructor(
    private val repository: TasksRepository
): UpdateTaskStateUseCase{
    override suspend fun invoke(task: TaskEntity, taskState: TaskState) =
        repository.updatetaskState(
            taskEntity = task,
            taskState = taskState
        )
}
