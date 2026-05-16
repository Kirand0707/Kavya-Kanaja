package com.example.kavyakanaja.data.local

import com.example.kavyakanaja.data.local.JsonPoemReader
import android.content.Context
import com.example.kavyakanaja.model.Poem

object LocalPoemData {

    fun getPoems(context: Context): List<Poem> {
        return JsonPoemReader.loadPoems(context)
    }
}