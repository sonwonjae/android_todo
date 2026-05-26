package com.example.todo.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query

import com.example.todo.data.local.TodoEntity

@Dao
interface TodoDao {
    @Query("SELECT * FROM todos")
    suspend fun getAll(): List<TodoEntity>

    @Query("SELECT * FROM todos WHERE id IN (:todoIds)")
    suspend fun loadAllByIds(todoIds: IntArray): List<TodoEntity>

    @Query("SELECT * FROM todos WHERE title LIKE '%' || :title || '%'")
    suspend fun findByTitle(title: String): TodoEntity

    @Insert
    suspend fun insertAll(vararg todos: TodoEntity)

    @Delete
    suspend fun delete(todo: TodoEntity)
}