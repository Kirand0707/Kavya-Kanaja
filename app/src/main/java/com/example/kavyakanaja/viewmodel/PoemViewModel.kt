package com.example.kavyakanaja.viewmodel

import androidx.lifecycle.ViewModel
import com.example.kavyakanaja.model.Poem

class PoemViewModel : ViewModel() {

    var poems: List<Poem> = emptyList()

    fun loadPoems(poemList: List<Poem>) {
        poems = poemList
    }

    fun getPoemById(id: String): Poem? {
        return poems.find { it.id == id }
    }
}