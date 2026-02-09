package com.prashant.kaizen.data.repository

import com.prashant.kaizen.data.local.Skill
import com.prashant.kaizen.data.local.SkillDao
import com.prashant.kaizen.domain.repository.SkillRepository
import kotlinx.coroutines.flow.Flow

class SkillRepositoryImpl(private val skillDao: SkillDao): SkillRepository {
    override fun getSkills(): Flow<List<Skill>> {
        return skillDao.getAllSkills()
    }

    override fun getSkillById(id: Int): Flow<Skill?> {
        return skillDao.getSkillById(id)
    }

    override suspend fun addSkill(skill: Skill) {
       skillDao.insertSkill(skill)
    }

    override suspend fun updateSkill(skill: Skill) {
        skillDao.updateSkill(skill)
    }

    override suspend fun deleteSkill(skill: Skill) {
        skillDao.delete(skill)
    }

}