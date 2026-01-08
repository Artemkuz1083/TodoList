package com.example.threadsandprocesses.presenter

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.threadsandprocesses.data.model.TaskEntity
import com.example.threadsandprocesses.data.model.TaskState
import com.example.threadsandprocesses.domain.GetTaskUseCase
import com.example.threadsandprocesses.domain.UpdateTaskStateUseCase
import kotlinx.coroutines.launch
import okhttp3.internal.concurrent.Task
import javax.inject.Inject

class MainViewModel @Inject constructor(
    private val getTaskUseCase: GetTaskUseCase,
    private val updateTaskStateUseCase: UpdateTaskStateUseCase
) : ViewModel() {
    private val _tasks = MutableLiveData<List<TaskEntity>>()
    val tasks: LiveData<List<TaskEntity>>
        get() = _tasks

    init {
        viewModelScope.launch {
            val tasks = getTaskUseCase().collect{
                _tasks.postValue(it)
            }
        }
    }


    fun changeTaskState(task: TaskEntity, taskState: TaskState){
        viewModelScope.launch {
            updateTaskStateUseCase(
                task= task,
                taskState=taskState,
                )
        }
    }
}
