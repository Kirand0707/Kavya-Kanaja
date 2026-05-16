package com.example.kavyakanaja.data.local

import android.content.Context

object AssetPoemReader {

    fun readPoemFromAssets(
        context: Context,
        fileName: String
    ): String {

        return context.assets
            .open(fileName)
            .bufferedReader()
            .use { it.readText() }
    }
}