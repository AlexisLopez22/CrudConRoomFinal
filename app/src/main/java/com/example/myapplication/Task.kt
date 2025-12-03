package com.example.myapplication

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tasks")
data class Task(
    @PrimaryKey(autoGenerate = true)
    public val id: Int = 0,

    @ColumnInfo(name = "task_title")
    public val title: String,

    @ColumnInfo(name = "task_description")
    public val description: String?,

    @ColumnInfo(name = "created_at")
    public val createdAt: Long,

    @ColumnInfo(name = "is_completed")
    public val isCompleted: Boolean = false
)