package com.example.kavyakanaja.ui.screens

import androidx.compose.material3.Scaffold
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.kavyakanaja.ui.components.ProfileOption

@Composable
fun ProfileScreen(
    navController: NavController,

    darkTheme: Boolean,

    onThemeChange: (Boolean) -> Unit
) {
    var showAboutDialog by remember {

        mutableStateOf(false)
    }

    var showThemeDialog by remember {

        mutableStateOf(false)
    }
    Scaffold(

        bottomBar = {

            NavigationBar {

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
                            contentDescription = "Home"
                        )
                    },

                    label = {
                        Text("Home")
                    }
                )

                NavigationBarItem(
                    selected = false,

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
                    selected = true,

                    onClick = { },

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
                .padding(24.dp),

            horizontalAlignment =
                Alignment.CenterHorizontally
        ) {

            Surface(
                modifier = Modifier.size(120.dp),

                shape = CircleShape,

                color =
                    MaterialTheme.colorScheme.primaryContainer
            ) {

                Box(
                    modifier = Modifier.fillMaxSize(),

                    contentAlignment =
                        Alignment.Center
                ) {

                    Icon(
                        Icons.Default.Person,

                        contentDescription = "Profile",

                        modifier = Modifier.size(60.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Poetry Explorer",

                style =
                    MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text =
                    "Exploring the beauty of Kannada poetry.",

                style =
                    MaterialTheme.typography.bodyLarge,

                lineHeight = 26.sp
            )

            Spacer(modifier = Modifier.height(32.dp))

            ProfileOption(
                title = "Favorites",

                subtitle =
                    "View your saved poems",

                onClick = {
                    navController.navigate("favorites")
                }
            )

            Spacer(modifier = Modifier.height(12.dp))
            ProfileOption(
                title = "Dark Mode",

                subtitle =
                    "Toggle app theme",

                onClick = {

                    showThemeDialog = true
                }
            )

            if (showThemeDialog) {

                AlertDialog(

                    onDismissRequest = {

                        showThemeDialog = false
                    },

                    confirmButton = {

                        TextButton(
                            onClick = {

                                showThemeDialog = false
                            }
                        ) {

                            Text("Done")
                        }
                    },

                    title = {

                        Text("Dark Mode")
                    },

                    text = {

                        Row(
                            horizontalArrangement =
                                Arrangement.SpaceBetween,

                            modifier =
                                Modifier.fillMaxWidth(),

                            verticalAlignment =
                                Alignment.CenterVertically
                        ) {

                            Text("Enable Dark Mode")

                            Switch(
                                checked = darkTheme,

                                onCheckedChange = {

                                    onThemeChange(it)
                                }
                            )
                        }
                    }
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            ProfileOption(
                title = "About Kavya-Kanaja",

                subtitle =
                    "Modern Kannada poetry experience",

                onClick = {

                    showAboutDialog = true
                }

            )
            if (showAboutDialog) {

                AlertDialog(

                    onDismissRequest = {

                        showAboutDialog = false
                    },

                    confirmButton = {

                        TextButton(
                            onClick = {

                                showAboutDialog = false
                            }
                        ) {

                            Text("OK")
                        }
                    },

                    title = {

                        Text("About Kavya-Kanaja")
                    },

                    text = {

                        Text(
                            "Kavya-Kanaja is a modern Kannada poetry app designed to celebrate timeless literature through a clean and immersive reading experience."
                        )
                    }
                )
            }

        }
    }
}