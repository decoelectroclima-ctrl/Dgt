package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.data.model.ExamAttemptEntity
import com.example.data.model.FlashcardEntity
import com.example.data.model.LessonEntity
import com.example.data.model.QuestionEntity

@Database(
    entities = [
        LessonEntity::class,
        FlashcardEntity::class,
        QuestionEntity::class,
        ExamAttemptEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class CarnetCDatabase : RoomDatabase() {
    abstract fun lessonDao(): LessonDao
    abstract fun flashcardDao(): FlashcardDao
    abstract fun questionDao(): QuestionDao
    abstract fun examAttemptDao(): ExamAttemptDao

    companion object {
        @Volatile
        private var INSTANCE: CarnetCDatabase? = null

        fun getInstance(context: Context): CarnetCDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    CarnetCDatabase::class.java,
                    "carnet_c_dgt.db"
                )
                    .fallbackToDestructiveMigration(dropAllTables = true)
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
