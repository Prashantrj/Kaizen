package com.prashant.kaizen.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface SkillDao{
    @Insert
    suspend fun  insertSkill(skill:Skill)

    @Query("SELECT * FROM skills ")
    fun getAllSkills() : Flow<List<Skill>>

    @Query("SELECT * FROM skills WHERE id= :id")
    fun getSkillById(id: Int) : Flow<Skill>
    @Update
    suspend fun updateSkill(skill: Skill)

    @Delete
    suspend fun delete(skill: Skill)
}