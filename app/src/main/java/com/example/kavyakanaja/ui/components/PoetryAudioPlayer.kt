package com.example.kavyakanaja.ui.components

import android.media.MediaPlayer
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay

@Composable
fun PoetryAudioPlayer(
    mediaPlayer: MediaPlayer,
    modifier: Modifier = Modifier
) {

    // Local state for UI representation
    var isPlaying by remember { mutableStateOf(false) }
    var sliderPosition by remember {
        mutableStateOf(0f)
    }
    val duration = mediaPlayer.duration.toFloat()
    var currentPosition by remember {
        mutableStateOf(0)
    }

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        color = Color(0xFF121212), // Spotify Dark Background
        shape = RoundedCornerShape(24.dp)
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Poem Info Mini
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {

            }

            Spacer(modifier = Modifier.height(16.dp))

            // Progress Bar
            Slider(
                value = sliderPosition,
                onValueChange = {

                    sliderPosition = it

                    mediaPlayer.seekTo(
                        (it * duration).toInt()
                    )

                },

                colors = SliderDefaults.colors(
                    thumbColor = Color.White,
                    activeTrackColor = Color.White,
                    inactiveTrackColor = Color.Gray.copy(alpha = 0.3f)
                ),

                modifier = Modifier.fillMaxWidth()
            )
            LaunchedEffect(Unit) {

                while (true) {

                    if (mediaPlayer.isPlaying) {

                        currentPosition = mediaPlayer.currentPosition

                        sliderPosition =
                            mediaPlayer.currentPosition.toFloat() /
                                    mediaPlayer.duration.toFloat()

                    }

                    delay(300)
                }
            }

            // Time Labels
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = formatTime(currentPosition),
                    color = Color.Gray,
                    style = MaterialTheme.typography.labelSmall
                )

                Text(
                    text = formatTime(duration.toInt()),
                    color = Color.Gray,
                    style = MaterialTheme.typography.labelSmall
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Playback Controls
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {

                // Rewind Button
                IconButton(
                    onClick = {

                        val newPosition =
                            mediaPlayer.currentPosition - 10000

                        mediaPlayer.seekTo(
                            if (newPosition > 0)
                                newPosition
                            else
                                0
                        )
                    }
                ) {
                    Icon(
                        imageVector = Icons.Default.FastRewind,
                        contentDescription = "Previous",
                        tint = Color.White,
                        modifier = Modifier.size(36.dp)
                    )
                }

                Spacer(modifier = Modifier.width(24.dp))

                // Play / Stop Button
                FloatingActionButton(
                    onClick = {

                        if (mediaPlayer.isPlaying) {
                            mediaPlayer.pause()
                            isPlaying = false
                        } else {
                            mediaPlayer.start()
                            isPlaying = true
                        }

                    },
                    containerColor = Color.White,
                    contentColor = Color.Black,
                    shape = RoundedCornerShape(50),
                    modifier = Modifier.size(72.dp)
                ) {
                    Icon(
                        imageVector =
                            if (isPlaying)
                                Icons.Default.Stop
                            else
                                Icons.Default.PlayArrow,

                        contentDescription =
                            if (isPlaying)
                                "Stop"
                            else
                                "Play",

                        modifier = Modifier.size(36.dp)
                    )
                }

                Spacer(modifier = Modifier.width(24.dp))

                // Forward Button
                IconButton(
                    onClick = {

                        val newPosition =
                            mediaPlayer.currentPosition + 10000

                        mediaPlayer.seekTo(
                            if (newPosition < mediaPlayer.duration)
                                newPosition
                            else
                                mediaPlayer.duration
                        )
                    }
                ) {
                    Icon(
                        imageVector = Icons.Default.FastForward,
                        contentDescription = "Next",
                        tint = Color.White,
                        modifier = Modifier.size(36.dp)
                    )
                }
            }
        }
    }

}
fun formatTime(milliseconds: Int): String {

    val minutes = milliseconds / 1000 / 60
    val seconds = (milliseconds / 1000) % 60

    return String.format("%d:%02d", minutes, seconds)
}