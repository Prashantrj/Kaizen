package com.prashant.kaizen.domain.repository

import com.prashant.kaizen.data.local.Skill
import kotlinx.coroutines.flow.Flow

interface SkillRepository{

    fun getSkills(): Flow<List<Skill>>
    fun getSkillById(id: Int): Flow<Skill?>
    suspend fun addSkill(skill: Skill)
    suspend fun updateSkill(skill: Skill)
    suspend fun deleteSkill(skill: Skill)
}