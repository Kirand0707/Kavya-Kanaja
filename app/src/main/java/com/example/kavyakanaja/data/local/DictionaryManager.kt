package com.example.kavyakanaja.data.local

import android.content.Context
import org.json.JSONObject

object DictionaryManager {

    private var dictionary: Map<String, String> = emptyMap()

    fun loadDictionary(context: Context) {

        if (dictionary.isNotEmpty()) return

        val jsonString = context.assets
            .open("dictionary.json")
            .bufferedReader()
            .use { it.readText() }

        val jsonObject = JSONObject(jsonString)

        val tempMap = mutableMapOf<String, String>()

        jsonObject.keys().forEach { key ->
            tempMap[key] = jsonObject.getString(key)
        }

        dictionary = tempMap
    }

    fun getMeaning(word: String): String {

        return dictionary[word.trim().lowercase()]
            ?: "Meaning not found"
    }
}