package com.example.threadsandprocesses.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.threadsandprocesses.data.model.TaskEntity

@Database(
    entities = [
        TaskEntity::class,
    ],
    version = 1
)



abstract class TaskDatabase: RoomDatabase() {
    abstract val tasksDAO: TasksDAO
}