package com.example.kavyakanaja.data.local

import android.content.Context
import com.example.kavyakanaja.model.Poem
import org.json.JSONArray

object JsonPoemReader {

    fun loadPoems(context: Context): List<Poem> {

        val jsonString = context.assets
            .open("poems.json")
            .bufferedReader()
            .use { it.readText() }

        val jsonArray = JSONArray(jsonString)

        val poems = mutableListOf<Poem>()

        for (i in 0 until jsonArray.length()) {

            val obj = jsonArray.getJSONObject(i)

            val poem = Poem(
                id = obj.optString("id", ""),
                title = obj.optString("title", ""),
                poet = obj.optString("poet", ""),
                preview = obj.optString("preview", ""),
                content = obj.optString("content", ""),
                fileName = obj.optString("fileName", ""),
                audio = obj.optString("audio", ""),
                searchTags = obj.optString("searchTags", ""),
                category = obj.optString("category", "")
            )

            poems.add(poem)
        }

        return poems
    }
}
