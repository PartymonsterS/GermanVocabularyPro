package com.partymonsters.germanvocabularypro.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "words")
data class WordEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val germanWord: String,

    val translation: String,

    val example: String = "",

    val isLearned: Boolean = false
)