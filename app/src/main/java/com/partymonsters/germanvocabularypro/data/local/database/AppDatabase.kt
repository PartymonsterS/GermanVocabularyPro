package com.partymonsters.germanvocabularypro.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.partymonsters.germanvocabularypro.data.local.dao.WordDao
import com.partymonsters.germanvocabularypro.data.local.entity.WordEntity

@Database(
    entities = [WordEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun wordDao(): WordDao

}