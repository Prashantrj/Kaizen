package com.prashant.kaizen.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Suppress("unused")
@Database(entities = [Skill::class], version=1, exportSchema = false)
abstract class SkillDataBase : RoomDatabase(){

    abstract fun SkillDao(): SkillDao
}