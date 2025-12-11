# VoiceGenius Android Demo Guide

This guide explains how to run the VoiceGenius demo on the Android Emulator using the Sidecar backend.

## Prerequisites
1.  **Android Studio**: Latest version with an Emulator (API 31+ recommended).
2.  **Python**: For the sidecar backend.
3.  **Microphone**: A working microphone on your host machine.

## Step 1: Start the Backend
The app communicates with a local Python server ("Sidecar") to simulate LLM responses.

1.  Open a terminal in the `android` directory.
2.  Navigate to `sidecar`:
    ```bash
    cd sidecar
    source venv/bin/activate
    python sidecar.py
    ```
3.  Verify output:
    ```text
    Running on http://127.0.0.1:8080
    ```

## Step 2: Configure the Emulator
You must ensure the Emulator can "hear" you.

1.  Open **Device Manager** in Android Studio.
2.  Edit your Virtual Device (Pencil icon).
3.  Click **Show Advanced Settings**.
4.  Ensure **Camera** Front/Back are set to `Webcam0` (this often forces audio passthrough enabled).
5.  **Critical for Mac Users**: Go to **System Settings > Privacy & Security > Microphone** and ensure **Android Studio** has permission.

## Step 3: Run the App
1.  Open this project (the `android` folder) in Android Studio.
2.  Select the `app` configuration.
3.  Click **Run** (Green Play Arrow).
4.  When the app launches, grant **Microphone Permission** ("While using the app").

## Step 4: Verify Functionality
1.  **Visualizer**: You should see a blue breathing orb.
2.  **Speak**: Tap the round button (turns Red). Say "Hello".
3.  **Logs**: Check Logcat for "SidecarLLMService":
    ```text
    D/AudioCaptureService: Audio recording started
    D/SpeechRecognizerClient: STT Result: hello
    D/SidecarLLMService: Response: Hello there! I am VoiceGenius.
    ```
4.  **Listen**: The emulator should speak the response back to you.

## Troubleshooting
-   **Orb doesn't move when I speak**: Restart the Emulator (Cold Boot).
-   **App crashes**: Check Logcat. Common issue: `Manifest` permission missing (fixed in Phase 2) or Network Security Policy (fixed in Phase 5).
