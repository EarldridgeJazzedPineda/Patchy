package io.github.earldridgejazzedpineda.patchy

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import io.github.earldridgejazzedpineda.patchy.ui.theme.PatchyTheme

enum class Destination(
    val icon: ImageVector,
    val label: String,
    val route: String
) {
    HOME(Icons.Default.Home, "Home", "home"),
    PATCHY_AI(Icons.Default.Star, "Patchy AI", "patchy_ai"),
    PROFILE(Icons.Default.AccountCircle, "Profile", "profile")
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PatchyTheme {
                val startDestination = Destination.HOME
                var selectedDestination by rememberSaveable { mutableIntStateOf(startDestination.ordinal) }
                val navController = rememberNavController()
                val postViewModel: PostViewModel = viewModel()
                val aiViewModel: AIViewModel = viewModel()
                val profileViewModel: ProfileViewModel = viewModel()
                val changeDestination: (Destination) -> Unit = {
                    navController.navigate(it.route)
                    selectedDestination = it.ordinal
                }

                Scaffold(
                    bottomBar = { PatchyNavBar(selectedDestination, changeDestination) }
                ) { contentPadding ->
                    NavHost(navController, startDestination.route, Modifier.padding(contentPadding)) {
                        Destination.entries.forEach { destination ->
                            composable(destination.route) {
                                when (destination) {
                                    Destination.HOME -> HomeScreen(postViewModel, changeDestination)
                                    Destination.PATCHY_AI -> PatchyAIScreen(aiViewModel, changeDestination)
                                    Destination.PROFILE -> ProfileScreen(profileViewModel)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun PatchyNavBar(
    selectedDestination: Int,
    changeDestination: (Destination) -> Unit
) {
    NavigationBar {
        Destination.entries.forEachIndexed { index, destination ->
            NavigationBarItem(
                selected = selectedDestination == index,
                onClick = { changeDestination(destination) },
                icon = {
                    Icon(
                        destination.icon,
                        contentDescription = destination.label
                    )
                },
                label = { Text(destination.label) }
            )
        }
    }
}

@Composable
fun HomeScreen(
    postViewModel: PostViewModel,
    changeDestination: (Destination) -> Unit
) {
    PostFeed(postViewModel, changeDestination)
}