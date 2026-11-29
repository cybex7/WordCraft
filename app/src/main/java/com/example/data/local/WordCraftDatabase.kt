package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        LevelProgressEntity::class,
        UserVocabularyEntity::class,
        TranslationCacheEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class WordCraftDatabase : RoomDatabase() {
    abstract fun dao(): WordCraftDao

    companion object {
        @Volatile
        private var INSTANCE: WordCraftDatabase? = null

        fun getInstance(context: Context): WordCraftDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    WordCraftDatabase::class.java,
                    "wordcraft_database"
                ).fallbackToDestructiveMigration(dropAllTables = true)
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
