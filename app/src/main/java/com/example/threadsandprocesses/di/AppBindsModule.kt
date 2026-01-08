package com.example.threadsandprocesses.di

import android.app.Application
import android.content.Context
import androidx.room.Room
import com.example.threadsandprocesses.data.TasksRepository
import com.example.threadsandprocesses.data.TasksRepositoryImpl
import com.example.threadsandprocesses.data.database.TaskDatabase
import com.example.threadsandprocesses.data.database.TasksDAO
import com.example.threadsandprocesses.domain.CreateTaskUseCase
import com.example.threadsandprocesses.domain.CreateTaskUseCaseImpl
import com.example.threadsandprocesses.domain.GetTaskUseCase
import com.example.threadsandprocesses.domain.GetTaskUseCaseImpl
import com.example.threadsandprocesses.domain.UpdateTaskStateUseCase
import com.example.threadsandprocesses.domain.UpdateTaskUseCaseImpl

import dagger.Binds
import dagger.Module
import dagger.Provides
import javax.inject.Singleton
import kotlin.contracts.contract
@Module
interface AppBindsModule {
    @Binds
    @Singleton
    fun bindTasksRepository(impl: TasksRepositoryImpl): TasksRepository

    @Binds
    @Singleton
    fun bindGetTasksUseCase(impl: GetTaskUseCaseImpl): GetTaskUseCase

    @Binds
    @Singleton
    fun bindUpdateTasksStateUseCase(impl: UpdateTaskUseCaseImpl): UpdateTaskStateUseCase

    @Binds
    @Singleton
    fun bindCreateTaskUseCase(impl: CreateTaskUseCaseImpl): CreateTaskUseCase

    companion object{

        @Provides
        fun provideContext(
            app: Application
        ): Context =
            app.applicationContext

        @Provides
        @Singleton
        fun provideDb(
            context: Context,
        ): TaskDatabase =
            Room.databaseBuilder(
                context,
                TaskDatabase::class.java,
                "tasks.db"
            ).build()

        @Provides
        @Singleton
        fun provideDao(
            db: TaskDatabase
        ): TasksDAO =
            db.tasksDAO
    }

}
