package com.example.smart_notes.ui.notes

import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.PushPin
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.PushPin
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.smart_notes.util.OcrUtils
import com.example.smart_notes.util.PdfUtils
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NoteDetailScreen(
    noteId: Int,
    navController: NavController,
    viewModel: NotesViewModel
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    var title by remember { mutableStateOf("") }
    var content by remember { mutableStateOf("") }

    // Observe the current note from ViewModel
    val noteState by viewModel.currentNote.collectAsState()

    // Load data when screen opens
    LaunchedEffect(noteId) {
        if (noteId != -1) {
            viewModel.getNote(noteId)
        }
    }

    // Update text fields when note loads
    LaunchedEffect(noteState) {
        val current = noteState
        if (noteId != -1 && current != null) {
            // Only update if text fields are empty to avoid overwriting user typing
            if (title.isEmpty()) title = current.title
            if (content.isEmpty()) content = current.content
        }
    }

    val galleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let { safeUri ->
            scope.launch {
                try {
                    val extractedText = OcrUtils.extractTextFromUri(context, safeUri)
                    content = if (content.isEmpty()) extractedText else "$content\n\n$extractedText"
                    Toast.makeText(context, "Text scanned!", Toast.LENGTH_SHORT).show()
                } catch (e: Exception) {
                    Toast.makeText(context, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    val pdfLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/pdf")
    ) { uri: Uri? ->
        uri?.let { safeUri ->
            scope.launch(Dispatchers.IO) {
                try {
                    val outputStream = context.contentResolver.openOutputStream(safeUri)
                    if (outputStream != null) {
                        PdfUtils.createPdf(outputStream, title, content)
                        launch(Dispatchers.Main) { Toast.makeText(context, "PDF Saved!", Toast.LENGTH_SHORT).show() }
                    }
                } catch (e: Exception) {
                    launch(Dispatchers.Main) { Toast.makeText(context, "Error saving PDF", Toast.LENGTH_SHORT).show() }
                }
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (noteId == -1) "New Note" else "Edit Note") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    // 1. PIN BUTTON
                    IconButton(onClick = {
                        if (noteId != -1) {
                            noteState?.let { viewModel.togglePin(it) }
                            val msg = if (noteState?.isPinned == true) "Unpinned" else "Pinned to top"
                            Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
                        } else {
                            Toast.makeText(context, "Save note first to pin", Toast.LENGTH_SHORT).show()
                        }
                    }) {
                        val isPinned = noteState?.isPinned == true
                        Icon(
                            imageVector = if (isPinned) Icons.Filled.PushPin else Icons.Outlined.PushPin,
                            contentDescription = "Pin Note"
                        )
                    }

                    // 2. OCR BUTTON
                    IconButton(onClick = { galleryLauncher.launch("image/*") }) {
                        Icon(Icons.Default.Info, contentDescription = "Scan")
                    }

                    // 3. AI SUMMARY BUTTON
                    IconButton(onClick = {
                        if (content.isNotEmpty()) {
                            viewModel.summarizeCurrentText(content) { res ->
                                content += "\n\n$res"
                            }
                        }
                    }) {
                        Icon(Icons.Default.Star, contentDescription = "Summary")
                    }

                    // 4. PDF BUTTON
                    IconButton(onClick = {
                        val fileName = if (title.isBlank()) "Note.pdf" else "$title.pdf"
                        pdfLauncher.launch(fileName)
                    }) {
                        Icon(Icons.Default.Share, contentDescription = "PDF")
                    }

                    // 5. DELETE BUTTON
                    if (noteId != -1) {
                        IconButton(onClick = {
                            noteState?.let { viewModel.deleteNote(it) }
                            navController.popBackStack()
                        }) {
                            Icon(Icons.Default.Delete, contentDescription = "Delete")
                        }
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {
                viewModel.saveNote(title, content, if (noteId == -1) 0 else noteId)
                navController.popBackStack()
            }) {
                Icon(Icons.Default.Check, contentDescription = "Save")
            }
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp).fillMaxSize()) {
            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("Title") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            Spacer(modifier = Modifier.height(16.dp))
            OutlinedTextField(
                value = content,
                onValueChange = { content = it },
                label = { Text("Start typing...") },
                modifier = Modifier.fillMaxSize().weight(1f)
            )
        }
    }
}