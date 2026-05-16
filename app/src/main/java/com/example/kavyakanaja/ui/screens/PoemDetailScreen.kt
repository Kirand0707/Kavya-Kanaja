package com.example.kavyakanaja.ui.screens

import android.media.MediaPlayer
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kavyakanaja.R
import com.example.kavyakanaja.data.local.AssetPoemReader
import com.example.kavyakanaja.data.local.DictionaryManager
import com.example.kavyakanaja.model.Poem
import com.example.kavyakanaja.ui.components.PoetryAudioPlayer
import com.google.accompanist.flowlayout.FlowRow

@OptIn(
    ExperimentalMaterial3Api::class,
    ExperimentalFoundationApi::class,
    ExperimentalLayoutApi::class
)
@Composable
fun PoemDetailScreen(poem: Poem, onBack: () -> Unit) {

    var showMeaningDialog by remember {

        mutableStateOf(false)
    }
    var selectedMeaning by remember {

        mutableStateOf("")
    }

    val context = LocalContext.current
    LaunchedEffect(Unit) {
        DictionaryManager.loadDictionary(context)
    }

    val poemText = remember {
        AssetPoemReader.readPoemFromAssets(
            context,
            poem.fileName
        )
    }

    val audioResId = remember(poem.audio) {

        context.resources.getIdentifier(
            poem.audio,
            "raw",
            context.packageName
        )
    }

    val mediaPlayer = remember {

        if (audioResId != 0) {

            MediaPlayer.create(
                context,
                audioResId
            ) ?: MediaPlayer()

        } else {

            MediaPlayer()
        }
    }


    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Reading") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(innerPadding)
                .padding(horizontal = 24.dp, vertical = 18.dp)
        ) {

            Text(
                text = poem.title,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "by ${poem.poet}",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(bottom = 24.dp)
            )
            PoetryAudioPlayer(mediaPlayer = mediaPlayer)
            Spacer(modifier = Modifier.height(24.dp))

            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                poemText.lines().forEach { line ->

                    FlowRow {

                        line.split(" ").forEach { word ->

                            Text(

                                text = "$word ",

                                maxLines = 1,

                                style = MaterialTheme.typography.bodyLarge.copy(
                                    lineHeight = 42.sp,
                                    color = MaterialTheme.colorScheme.onBackground
                                ),

                                modifier = Modifier
                                    .padding(end = 4.dp)

                                    .combinedClickable(

                                        onClick = { },

                                        onLongClick = {

                                            val cleanWord = word
                                                .trim()
                                                .replace(",", "")
                                                .replace(".", "")
                                                .replace("!", "")
                                                .replace("?", "")
                                                .replace(";", "")
                                                .replace(":", "")

                                            selectedMeaning =
                                                DictionaryManager.getMeaning(cleanWord.lowercase())

                                            showMeaningDialog = true
                                        }
                                    )
                            )
                        }
                    }
                }
            }
            if (showMeaningDialog) {

                AlertDialog(

                    onDismissRequest = {
                        showMeaningDialog = false
                    },

                    confirmButton = {

                        TextButton(
                            onClick = {
                                showMeaningDialog = false
                            }
                        ) {
                            Text("OK")
                        }
                    },

                    title = {
                        Text("Word Meaning")
                    },

                    text = {
                        Text(selectedMeaning)
                    }
                )
            }

            Column {

                Spacer(
                    modifier =
                        Modifier.height(20.dp)
                )

                Spacer(
                    modifier =
                        Modifier.height(16.dp)
                )
                Spacer(
                    modifier =
                        Modifier.height(20.dp)
                )

                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {

                }
            }
        }
    }
    if (showMeaningDialog) {

        AlertDialog(

            onDismissRequest = {

                showMeaningDialog = false
            },

            confirmButton = {

                TextButton(
                    onClick = {

                        showMeaningDialog = false
                    }
                ) {

                    Text("Close")
                }
            },

            title = {

                Text("Word Meaning")
            },

            text = {

                Text(selectedMeaning)
            }
        )
    }
    DisposableEffect(Unit) {
        onDispose {
            mediaPlayer.release()
        }
    }
}