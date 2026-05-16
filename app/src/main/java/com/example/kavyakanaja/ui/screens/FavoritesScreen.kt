package com.example.kavyakanaja.ui.screens

import androidx.compose.material3.Scaffold
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Person
import androidx.compose.ui.Alignment
import androidx.compose.material3.MaterialTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.kavyakanaja.data.local.FavoriteManager
import com.example.kavyakanaja.model.Poem
import com.example.kavyakanaja.ui.components.PoemCard
import androidx.compose.ui.platform.LocalContext

@Composable
fun FavoritesScreen(
    navController: NavController,
    poems: List<Poem>
) {

    val context = LocalContext.current

    val favoritePoems = poems.filter {

        FavoriteManager.isFavorite(
            context,
            it.id
        )
    }

    Scaffold(

        bottomBar = {

            NavigationBar(
                containerColor =
                    MaterialTheme.colorScheme.surface,

                tonalElevation = 0.dp
            ) {

                NavigationBarItem(
                    selected = false,
                    onClick = {

                        navController.navigate("home") {

                            launchSingleTop = true
                        }
                    },
                    icon = {
                        Icon(
                            Icons.Default.Edit,
                            contentDescription = "Discover"
                        )
                    },
                    label = {
                        Text("Discover")
                    }
                )


                NavigationBarItem(
                    selected = true,
                    onClick = {
                        navController.navigate("favorites") {

                            launchSingleTop = true
                        }
                    },
                    icon = {
                        Icon(
                            Icons.Default.Favorite,
                            contentDescription = "Favorites"
                        )
                    },
                    label = {
                        Text("Favorites")
                    }
                )

                NavigationBarItem(
                    selected = false,
                    onClick = {
                        navController.navigate("profile") {

                            launchSingleTop = true
                        }
                    },
                    icon = {
                        Icon(
                            Icons.Default.Person,
                            contentDescription = "Profile"
                        )
                    },
                    label = {
                        Text("Profile")
                    }
                )
            }
        }

    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {

            Column {

                Text(
                    text = "Favorites ❤️",

                    style =
                        MaterialTheme.typography.headlineLarge
                )

                Spacer(
                    modifier = Modifier.height(6.dp)
                )

                Text(
                    text = "Your saved Kannada poems",

                    style =
                        MaterialTheme.typography.bodyLarge,

                    color =
                        MaterialTheme.colorScheme.outline
                )
            }

            Spacer(
                modifier =
                    Modifier.height(28.dp)
            )

            if (favoritePoems.isEmpty()) {

                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {

                        Text(
                            text = "❤️",

                            style =
                                MaterialTheme.typography.displayMedium
                        )

                        Spacer(
                            modifier = Modifier.height(12.dp)
                        )

                        Text(
                            text = "No favorites yet",

                            style =
                                MaterialTheme.typography.titleLarge
                        )

                        Spacer(
                            modifier = Modifier.height(6.dp)
                        )

                        Text(
                            text = "Save poems you love to revisit them anytime.",

                            style =
                                MaterialTheme.typography.bodyMedium,

                            color =
                                MaterialTheme.colorScheme.outline
                        )
                    }
                }

            } else {

                LazyColumn(
                    verticalArrangement =
                        Arrangement.spacedBy(16.dp)
                ) {

                    items(favoritePoems) { poem ->

                        PoemCard(
                            poem = poem
                        ) {

                            navController.navigate(
                                "detail/${poem.id}"
                            )
                        }
                    }
                }
            }
        }
    }
}