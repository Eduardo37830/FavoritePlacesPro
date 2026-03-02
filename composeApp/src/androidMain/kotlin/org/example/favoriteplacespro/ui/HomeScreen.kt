package org.example.favoriteplacespro.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.example.favoriteplacespro.data.PlaceStore
import org.example.favoriteplacespro.model.Place

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen() {
    var showForm by remember { mutableStateOf(false) }
    val places = loadPlaces()

    if (showForm) {
        AddPlaceScreen(onBack = { showForm = false })
    } else {
        Scaffold(
            floatingActionButton = {
                FloatingActionButton(onClick = { showForm = true }) {
                    Icon(Icons.Default.Add, contentDescription = "Add Place")
                }
            }
        ) { paddingValues ->
            Column(
                modifier = Modifier
                    .padding(paddingValues)
                    .padding(16.dp)
            ) {
                Text("Favorite Places", style = MaterialTheme.typography.headlineMedium)

                Spacer(modifier = Modifier.height(16.dp))

                places.forEach { place ->
                    PlaceRow(place)
                    Spacer(modifier = Modifier.height(8.dp))
                }
            }
        }
    }
}

@Composable
fun loadPlaces(): List<Place> {
    val state by PlaceStore.places.collectAsState()
    return state
}
