package com.example.learningmanagementsystem.lms.data.local

import androidx.room.Database
import androidx.room.RoomDatabase


@Database(
    entities = [TestEntity::class, QuestionEntity::class, OptionEntity::class,
        TestAttemptEntity::class, AttemptAnswerEntity::class],
    version = 2,
    exportSchema = true
)
abstract class TestDataBase : RoomDatabase(){
    abstract fun testDao(): TestDao
}