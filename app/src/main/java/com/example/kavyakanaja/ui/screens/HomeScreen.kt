package com.example.kavyakanaja.ui.screens

import java.time.LocalDate
import java.util.Calendar
import androidx.compose.material3.SuggestionChipDefaults
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.*
import com.example.kavyakanaja.model.Poem
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.kavyakanaja.ui.components.PoemCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    navController: NavController,
    poems: List<Poem>
){
    var searchQuery by remember {
        mutableStateOf("")
    }
    var selectedCategory by remember {
        mutableStateOf("All")
    }

    var isSearchVisible by remember {
        mutableStateOf(false)
    }

    val currentDay = Calendar
        .getInstance()
        .get(Calendar.DAY_OF_YEAR)

    val poemOfTheDay =

        if (poems.isNotEmpty())
            poems[currentDay % poems.size]
        else
            null
    val filteredPoems = poems.filter { poem ->

        val matchesSearch =

            poem.title.contains(
                searchQuery,
                ignoreCase = true
            ) ||

                    poem.poet.contains(
                        searchQuery,
                        ignoreCase = true
                    ) ||

                    poem.searchTags.contains(
                        searchQuery,
                        ignoreCase = true
                    )

        val matchesCategory =

            selectedCategory == "All" ||

                    poem.category == selectedCategory

        matchesSearch && matchesCategory
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        "Kavya-Kanaja",
                        fontWeight = FontWeight.SemiBold,
                        letterSpacing = 0.3.sp
                    )
                },
                /*navigationIcon = {
                    IconButton(onClick = { /* Menu */ }) {
                        Icon(Icons.Default.Menu, contentDescription = "Menu")
                    }
                }*/
                actions = {
                    IconButton(
                        onClick = {
                            isSearchVisible = !isSearchVisible
                        }
                    ) {
                        Icon(Icons.Default.Search, contentDescription = "Search")
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color.Transparent
                )
            )
        },
        bottomBar = {

            Column {


                NavigationBar(
                    containerColor =
                        MaterialTheme.colorScheme.surface,

                    tonalElevation = 0.dp
                ) {

                    NavigationBarItem(
                        selected = true,
                        onClick = { },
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
        },

        floatingActionButton = {
            FloatingActionButton(
                onClick = { /* Write */ },
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = Color.White,
                shape = RoundedCornerShape(20.dp)
            ) {
                Icon(Icons.Default.Add, contentDescription = "New Poem")
            }
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(
                start = 16.dp,
                end = 16.dp,
                top = 16.dp,
                bottom = 90.dp
            ),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            item {

                poemOfTheDay?.let { poem ->

                    Column {

                        Text(
                            text = "Poem of the Day",

                            style =
                                MaterialTheme.typography.headlineMedium,

                            fontWeight = FontWeight.Bold,

                            letterSpacing = (-0.5).sp
                        )

                        Spacer(
                            modifier =
                                Modifier.height(16.dp)
                        )

                        PoemCard(
                            poem = poem
                        ) {

                            navController.navigate(
                                "detail/${poem.id}"
                            )
                        }

                        Spacer(modifier = Modifier.height(16.dp))
                    }
                }
            }

            item {
                Column(modifier = Modifier.padding(bottom = 8.dp)) {
                    Text(
                        text = "Curated Collections",

                        style =
                            MaterialTheme.typography.headlineMedium,

                        fontWeight = FontWeight.Bold,

                        lineHeight = 42.sp,

                        letterSpacing = (-0.5).sp
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Discover the soul's rhythm through timeless verses.",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.outline
                    )
                }
            }
            item {

                AnimatedVisibility(
                    visible = isSearchVisible,

                    enter = fadeIn() +
                            expandVertically(),

                    exit = fadeOut() +
                            shrinkVertically()
                ) {

                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = {
                            searchQuery = it
                        },
                        modifier = Modifier.fillMaxWidth(),
                        label = {
                            Text("Search Poems")
                        },
                        singleLine = true
                    )
                }
            }

            item {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.padding(bottom = 8.dp)
                ) {
                    SuggestionChip(
                        onClick = {
                            selectedCategory = "All"
                        },

                        label = {
                            Text("All")
                        },

                        shape = RoundedCornerShape(12.dp),

                        colors = SuggestionChipDefaults.suggestionChipColors(

                            containerColor =

                                if (selectedCategory == "All")
                                    MaterialTheme.colorScheme.primary
                                else
                                    MaterialTheme.colorScheme.surfaceVariant
                        )
                    )

                    SuggestionChip(
                        onClick = {
                            selectedCategory = "Nature"
                        },

                        label = {
                            Text("Nature")
                        },

                        shape = RoundedCornerShape(12.dp),

                        colors = SuggestionChipDefaults.suggestionChipColors(

                            containerColor =

                                if (selectedCategory == "Nature")
                                    MaterialTheme.colorScheme.primary
                                else
                                    MaterialTheme.colorScheme.surfaceVariant
                        )
                    )
                    SuggestionChip(
                        onClick = {
                            selectedCategory = "Patriotism"
                        },

                        label = {
                            Text("Patriotism")
                        },

                        shape = RoundedCornerShape(12.dp),

                        colors = SuggestionChipDefaults.suggestionChipColors(

                            containerColor =

                                if (selectedCategory == "Patriotism")
                                    MaterialTheme.colorScheme.primary
                                else
                                    MaterialTheme.colorScheme.surfaceVariant
                        )
                    )

                    SuggestionChip(
                        onClick = {
                            selectedCategory = "Philosophy"
                        },

                        label = {
                            Text("Philosophy")
                        },

                        shape = RoundedCornerShape(12.dp),

                        colors = SuggestionChipDefaults.suggestionChipColors(

                            containerColor =

                                if (selectedCategory == "Philosophy")
                                    MaterialTheme.colorScheme.primary
                                else
                                    MaterialTheme.colorScheme.surfaceVariant
                        )
                    )
                }
            }

            if (filteredPoems.isEmpty()) {

                item {

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 80.dp),

                        verticalArrangement =
                            Arrangement.Center
                    ) {

                        Text(
                            text = "No poems found",

                            style =
                                MaterialTheme.typography.titleMedium
                        )
                    }
                }

            } else {

                items(
                    items = filteredPoems,
                    key = { it.id }
                ) { poem ->

                    PoemCard(poem = poem) {

                        navController.navigate(
                            "detail/${poem.id}"
                        )
                    }
                }
            }
        }
    }
}