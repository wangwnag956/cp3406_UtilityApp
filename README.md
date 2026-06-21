# Mindful Minute

Mindful Minute is a simple Android utility app designed to help users track their daily meditation progress. The app provides quick, at-a-glance information about the user's daily meditation goal, completed meditation time, progress percentage, and a daily mindfulness quote.

## Features

Main meditation tracking screen
Settings screen for personalisation
Daily meditation goal display
Completed meditation minutes tracking
Progress bar for daily meditation progress
Optional progress percentage display
Quick action buttons to add meditation time
Reset daily progress button
Daily mindfulness quote loaded from a network API
Quote mood preference selection
Material Design interface built with Jetpack Compose

## Screens

### Meditation Screen

The Meditation screen displays the user's daily meditation progress. It shows the completed meditation minutes, the current goal minutes, a progress bar, and an optional percentage display. Users can quickly add meditation time using the available buttons or reset their daily progress.

The screen also includes a Daily Mindfulness Quote card, which displays a quote retrieved from an external API.

### Settings Screen

The Settings screen allows the user to customise parts of the app experience. Users can adjust their daily meditation goal, choose whether the progress percentage is shown, and select a preferred quote mood such as Calm, Focus, Gratitude, or Motivation.

## Technologies Used

Kotlin
Android Studio
Jetpack Compose
Material Design 3
ViewModel
StateFlow
Repository Pattern
Retrofit
Gson Converter
Basic Dependency Injection

## Architecture

The app uses a simple MVVM-style architecture to separate UI, state management, and data access responsibilities.

`MainActivity` starts the app and provides dependencies to the UI.

`AppContainer` creates and stores app-level dependencies.

`QuoteApiService` defines the Retrofit API request.

`QuoteRepository` handles access to quote data from the network API.

`MeditationViewModel` stores and updates the UI state.

`MeditationUiState` represents the data shown on the screen.

`UtilityApp` provides the main app structure and navigation.

`UtilityScreen` displays the main meditation tracker.

`SettingsScreen` displays user settings.

## Network API

This app uses the ZenQuotes API to retrieve a random mindfulness quote. Retrofit is used to make the network request, and Gson is used to convert the JSON response into Kotlin data objects.

## How to Run the App

1. Clone this repository.
2. Open the project in Android Studio.
3. Wait for Gradle sync to finish.
4. Run the app on an Android emulator or a physical Android device.
5. Make sure the device has internet access so the quote API can load.

## Project Requirements Covered

This project includes the key requirements for CP3406 Assessment 1:

A utility-style mobile application
A main screen
A settings screen
Kotlin and modern Android APIs
Jetpack Compose UI
Material Design 3 components
ViewModel for UI state management
Repository pattern
Retrofit network API
Basic dependency injection using AppContainer
GitHub version control
README documentation

## AI Use Declaration

AI assistance was used during the development of this project to help with planning the app structure, writing Kotlin and Jetpack Compose code, debugging build errors, improving app functionality, preparing GitHub commit messages, and writing project documentation. The final code, app behaviour, and documentation were reviewed, tested, and submitted by the student.

## Author

Wang Zhiyuan