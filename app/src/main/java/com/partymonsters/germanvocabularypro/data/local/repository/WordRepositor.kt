package com.partymonsters.germanvocabularypro.data.local.repository

import com.partymonsters.germanvocabularypro.data.local.dao.WordDao
import com.partymonsters.germanvocabularypro.data.local.entity.WordEntity
import kotlinx.coroutines.flow.Flow

class WordRepository(
    private val wordDao: WordDao
) {

    fun getAllWords(): Flow<List<WordEntity>> {
        return wordDao.getAllWords()
    }

    suspend fun getWordById(id: Int): WordEntity? {
        return wordDao.getWordById(id)
    }

    suspend fun insertWord(word: WordEntity) {
        wordDao.insertWord(word)
    }

    suspend fun updateWord(word: WordEntity) {
        wordDao.updateWord(word)
    }

    suspend fun deleteWord(word: WordEntity) {
        wordDao.deleteWord(word)
    }
}