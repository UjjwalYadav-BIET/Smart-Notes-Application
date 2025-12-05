📝 Smart Notes App

A powerful, modern Android note-taking application built with Kotlin and Jetpack Compose.
This app goes beyond simple text entry by integrating AI Summarization, Optical Character Recognition (OCR), and PDF Export capabilities.

✨ Features

🤖 AI Summarization: Instantly summarizes long notes into concise bullet points using the Hugging Face Inference API (BART Model).

📷 OCR Scanning: Extract text directly from images using Google ML Kit (Text Recognition).

📌 Smart Organization: Pin important notes to the top and view them in a beautiful Staggered Grid Layout.

🔍 Instant Search: Filter notes by title or content in real-time.

👆 Swipe Gestures: Swipe to delete notes with an "Undo" option (Snackbar support).

📄 PDF Export: Convert any note into a formatted PDF document and share it.

💾 Offline First: All data is stored locally and securely using Room Database.

🛠️ Tech Stack

Language: Kotlin

UI Toolkit: Jetpack Compose (Material 3)

Architecture: MVVM (Model-View-ViewModel) + Repository Pattern

Dependency Injection: Dagger Hilt

Local Storage: Room Database

Networking: Retrofit & OkHttp

AI Service: Hugging Face API

Machine Learning: Google ML Kit (On-device OCR)

Navigation: Compose Navigation

📸 Screenshots

<!-- You can upload screenshots to your repo and link them here later -->

Home Screen             Detail & AI           Search & Pin


🚀 How to Run

Clone the repository:

git clone [https://github.com/your-username/smart-notes.git](https://github.com/your-username/smart-notes.git)


Open in Android Studio:
Open the project folder in the latest version of Android Studio (Koala/Ladybug recommended).

Configure API Key:

Get a free Access Token from Hugging Face.

Open app/src/main/java/com/example/smart_notes/data/repository/NoteRepository.kt.

Replace the placeholder token with your own:

private val apiToken = "Bearer hf_your_token_here"


Build & Run:
Sync Gradle and run the app on an emulator or physical device.

🤝 Contributing

Contributions are welcome! If you have ideas for new features (like Biometric Lock or Voice Notes), feel free to fork the repo and submit a Pull Request.

Fork the Project

Create your Feature Branch (git checkout -b feature/AmazingFeature)

Commit your Changes (git commit -m 'Add some AmazingFeature')

Push to the Branch (git push origin feature/AmazingFeature)

Open a Pull Request

📄 License

This project is open-source and available under the MIT License.
