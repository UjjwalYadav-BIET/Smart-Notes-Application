package com.example.smart_notes // UPDATED PACKAGE

import android.app.Application
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import dagger.hilt.android.AndroidEntryPoint
import dagger.hilt.android.HiltAndroidApp
// UPDATED IMPORTS
import com.example.smart_notes.ui.notes.NoteDetailScreen
import com.example.smart_notes.ui.notes.NotesListScreen
import com.example.smart_notes.ui.notes.NotesViewModel
import com.example.smart_notes.ui.theme.SmartNotesTheme

@HiltAndroidApp
class SmartNotesApp : Application()

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SmartNotesTheme {
                SmartNotesNavigation()
            }
        }
    }
}

@Composable
fun SmartNotesNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "notes_list") {
        composable("notes_list") {
            val viewModel = hiltViewModel<NotesViewModel>()
            NotesListScreen(navController, viewModel)
        }
        composable(
            route = "note_detail/{noteId}",
            arguments = listOf(navArgument("noteId") { type = NavType.IntType })
        ) { backStackEntry ->
            val viewModel = hiltViewModel<NotesViewModel>()
            val noteId = backStackEntry.arguments?.getInt("noteId") ?: -1
            NoteDetailScreen(noteId, navController, viewModel)
        }
    }
}