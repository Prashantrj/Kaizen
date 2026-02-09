@file:Suppress("unused")

package com.prashant.kaizen.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "skills")
data class Skill(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val millisPracticed: Long,
    val goalMinutes: Int
)