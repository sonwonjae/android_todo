package com.example.todo.data.local

import androidx.room.AutoMigration
import androidx.room.Database
import androidx.room.RenameTable
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    version = 2,
    entities = [TodoEntity::class],
)
abstract class AppDatabase : RoomDatabase() {


    abstract fun todoDao(): TodoDao
}

