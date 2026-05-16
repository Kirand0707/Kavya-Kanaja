package com.example.kavyakanaja.data.repository

import android.content.Context
import com.example.kavyakanaja.data.local.LocalPoemData

class PoemRepository {

    fun getAllPoems(context: Context) =
        LocalPoemData.getPoems(context)

    fun getPoemById(
        context: Context,
        id: String
    ) =
        LocalPoemData
            .getPoems(context)
            .find { it.id == id }
}