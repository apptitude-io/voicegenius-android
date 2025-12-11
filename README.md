# VoiceGenius Android

VoiceGenius is an advanced voice assistant application for Android that leverages local LLM inference and a Python sidecar backend for intelligent responses.

## Features

-   **Speech-to-Text**: Real-time audio transcription.
-   **Local LLM Integration**: Uses a Python sidecar for responses (with `llama.cpp` integration being prepared).
-   **Visualizer**: Interactive UI with breathing orb animations.
-   **Modern Tech Stack**: Built with Kotlin, Jetpack Compose, Hilt, and Coroutines.

## Prerequisites

-   **Android Studio**: Latest version (API 31+ Emulator recommended).
-   **Python 3.10+**: For the backend sidecar service.
-   **Microphone**: Functional microphone on the development machine.

## Setup & Running

### 1. Start the Backend Service
The Android app communicates with a local Python server ("Sidecar") for LLM processing.

1.  Navigate to the `sidecar` directory:
    ```bash
    cd sidecar
    ```
2.  Activate the virtual environment and run the server:
    ```bash
    source venv/bin/activate
    python sidecar.py
    ```
    *Ensure it's running on `http://127.0.0.1:8080`.*

### 2. Configure the Emulator
To ensure audio passthrough works correctly:

1.  Open **Device Manager** in Android Studio.
2.  Edit your Virtual Device -> **Show Advanced Settings**.
3.  Set **Camera** (Front/Back) to `Webcam0`.
4.  **macOS Users**: Grant **Android Studio** microphone access in **System Settings > Privacy & Security > Microphone**.

### 3. Build and Run the App
1.  Open this project in Android Studio.
2.  Select the `app` run configuration.
3.  Build and run on your configured emulator.
4.  Grant "Record Audio" permissions when prompted.

## Architecture

-   **Language**: Kotlin
-   **UI**: Jetpack Compose
-   **DI**: Hilt
-   **Async**: Coroutines & Flow
-   **Build System**: Gradle (Kotlin DSL)

## Troubleshooting

-   **No Audio/Visualizer movement**: Restart the Emulator (Cold Boot) and check host microphone settings.
-   **Connection Errors**: Ensure `sidecar.py` is running and accessible from the emulator.
