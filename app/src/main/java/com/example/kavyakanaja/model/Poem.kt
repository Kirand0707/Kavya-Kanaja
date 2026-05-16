package com.example.kavyakanaja.model

data class Poem(
    val id: String,
    val title: String,
    val poet: String,
    val preview: String,
    val content: String,
    val fileName: String,
    val audio: String,
    val searchTags: String,
    val category: String
)