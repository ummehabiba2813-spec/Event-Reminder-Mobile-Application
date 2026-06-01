# Event Reminder Mobile Application

A professional, feature-rich, and native Android application designed to streamline personal schedule management. This app allows users to create, track, and manage important academic, personal, and professional events while offering automated system alerts to prevent missed deadlines.

## Key Features
Complete CRUD Operations:Seamlessly Create, Read, Update, and Delete custom events.
Smart Categorization:Group events into tailored categories such as *Academic*, *Personal*, and *Work* for clean organization.
Dynamic Date & Time Pickers:Intuitive UI controls for precision scheduling of future deadlines and milestones.
Optimized Architecture:Native UI bindings ensuring lightweight operation and fast render times.

## Tech Stack & Architecture
Platform:Android 
Languages:Java / Kotlin
Build System:Gradle (Kotlin DSL / Groovy)
IDE:Android Studio
Data Storage:SQLite / Shared Preferences (Local state management)

## Repository Structure & Security

This repository follows industry-standard clean architecture practices. Heavy system files, compiled binaries, and temporary caches have been strictly excluded using a structured `.gitignore` to maintain repository lightweightness:

Excluded Directories:`build/`, `.gradle/`, `.idea/` (Android Studio user settings)
Excluded Assets:Generated `.apk` files and local system logs (`output-metadata.json`).

## Installation & Setup

To run this project locally in your Android Studio environment:

1. Clone the repository:
   ```bash
   git clone [https://github.com/ummehabiba2813-spec/Event-Reminder-Mobile-Application.git](https://github.com/ummehabiba2813-spec/Event-Reminder-Mobile-Application.git)
2. Open in Android Studio: Select the EventReminderProject root folder.

3. Sync Gradle: Let Android Studio download the required dependencies automatically.

4. Run: Connect an Android device via USB debugging or start an Emulator, then click Run App (Shift + F10).
