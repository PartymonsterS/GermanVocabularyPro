package com.partymonsters.germanvocabularypro.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.partymonsters.germanvocabularypro.data.local.entity.WordEntity
import com.partymonsters.germanvocabularypro.data.local.repository.WordRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class WordViewModel(
    private val repository: WordRepository
) : ViewModel() {

    val allWords: Flow<List<WordEntity>> = repository.getAllWords()

    fun insertWord(word: WordEntity) {
        viewModelScope.launch {
            repository.insertWord(word)
        }
    }

    fun updateWord(word: WordEntity) {
        viewModelScope.launch {
            repository.updateWord(word)
        }
    }

    fun deleteWord(word: WordEntity) {
        viewModelScope.launch {
            repository.deleteWord(word)
        }
    }
}