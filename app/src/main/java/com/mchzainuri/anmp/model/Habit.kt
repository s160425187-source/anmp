package com.mchzainuri.anmp.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "habit")
data class Habit(
    @PrimaryKey(autoGenerate = true)
    var id: Int = 0,
    var name: String = "",
    var description: String = "",
    var currentProgress: Int = 0,
    var goal: Int = 1,
    var unit: String = "",
    var iconResId: Int = 0,
    var username: String = ""
) {
    val isCompleted: Boolean
        get() = currentProgress >= goal
}