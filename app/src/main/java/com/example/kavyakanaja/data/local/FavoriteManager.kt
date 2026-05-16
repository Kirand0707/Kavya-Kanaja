package com.example.kavyakanaja.data.local

import android.content.Context
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import com.example.kavyakanaja.data.local.FavoriteManager

object FavoriteManager {

    private const val PREF_NAME = "favorites"
    private const val KEY_FAVORITES = "favorite_poems"

    fun toggleFavorite(
        context: Context,
        poemId: String
    ) {

        val prefs = context.getSharedPreferences(
            PREF_NAME,
            Context.MODE_PRIVATE
        )

        val favorites =
            prefs.getStringSet(
                KEY_FAVORITES,
                mutableSetOf()
            )?.toMutableSet()
                ?: mutableSetOf()

        if (favorites.contains(poemId)) {
            favorites.remove(poemId)
        } else {
            favorites.add(poemId)
        }

        prefs.edit()
            .putStringSet(
                KEY_FAVORITES,
                favorites
            )
            .apply()
    }

    fun isFavorite(
        context: Context,
        poemId: String
    ): Boolean {

        val prefs = context.getSharedPreferences(
            PREF_NAME,
            Context.MODE_PRIVATE
        )

        val favorites =
            prefs.getStringSet(
                KEY_FAVORITES,
                mutableSetOf()
            )

        return favorites?.contains(poemId) == true
    }
}