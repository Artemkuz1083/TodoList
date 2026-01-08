package com.example.threadsandprocesses.presenter.create

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.threadsandprocesses.appComponent
import com.example.threadsandprocesses.data.model.TaskEntity
import com.example.threadsandprocesses.data.model.TaskState
import com.example.threadsandprocesses.databinding.FragmentCreateTaskBinding
import com.example.threadsandprocesses.databinding.FragmentCreateTaskBinding.bind
import com.example.threadsandprocesses.di.viewModel.ViewModelFactory
import com.example.threadsandprocesses.domain.CreateTaskUseCase
import dev.androidbroadcast.vbpd.viewBinding
import kotlinx.coroutines.launch
import javax.inject.Inject

class CreateViewModel @Inject constructor(
    private val createTaskUseCase: CreateTaskUseCase
): ViewModel() {
    private var startDate: Long? = null
    private var endDate: Long? = null

    fun createTask(
        title: String?,
        description: String?,
    ){
        viewModelScope.launch {
            createTaskUseCase(
                TaskEntity(
                    title=title!!,
                    description = description!!,
                    startTime = startDate!!,
                    endTime = endDate!!,
                    state = TaskState.TODO,
                )
            )
        }
    }

    fun saveDates(start: Long?, end: Long?){
        startDate = start
        endDate = end
    }

}