# Moodle LMS Assignment App

A professional native Android application built with Kotlin and Jetpack Compose for a Moodle LMS technical assignment.

## Overview
This application integrates with Moodle REST APIs to display a user's enrolled courses, the details/sections of a selected course, and the user's grades. It uses Modern Android Development (MAD) practices including Jetpack Compose, MVVM Architecture, Coroutines, and modern UI/UX design paradigms.

## Features
- **Courses Screen**: View all enrolled courses with smooth animated progress indicators.
- **Course Details Screen**: View the contents/sections of a selected course with slide-in animations.
- **Grades Screen**: View all grades received by the user across different courses.
- **Modern UI & UX**: Implemented a responsive design system, soft card elevations, and elegant typography matching educational applications.
- **Robust Error Handling**: Graceful error and loading states via AnimatedVisibility crossfading.

## Tech Stack
- **Kotlin**: Primary language.
- **Jetpack Compose**: For building declarative UI.
- **Material 3**: The latest Android design system.
- **MVVM Architecture**: Clean separation of concerns.
- **Retrofit & OkHttp**: Networking and API integration.
- **Kotlin Coroutines & StateFlow**: Asynchronous programming and state management.
- **Navigation Compose**: In-app navigation.
- **Coil**: Image loading.

## Architecture
The app follows **Clean Architecture** principles, split into:
- `core`: Base classes, constants, state wrappers.
- `data`: Models, Remote Data Sources (Retrofit APIs), Repositories implementations.
- `domain`: Models, Usecases, Mapper classes, Repositories interfaces.
- `presentation`: UI components, Screens, ViewModels, Navigation, Theme.

## Folder Structure
```
app/src/main/java/com/example/moodleassignment/
├── core/
├── data/
│   ├── model/
│   ├── remote/
│   └── repository/
├── domain/
│   ├── mapper/
│   ├── model/
│   └── usecase/
├── presentation/
│   ├── components/
│   ├── courses/
│   ├── details/
│   ├── grades/
│   ├── navigation/
│   └── theme/
└── MainActivity.kt
```

## Setup Instructions
1. Clone this repository or open the project in **Android Studio Koala** (or newer).
2. Sync the Gradle files.
3. Build and Run the app on an emulator or physical device running Android 7.0 (API 24) or higher.
4. Note: No additional configuration is required as the Moodle token and base URL are hardcoded into the `Constants.kt` file as per assignment instructions.

## Error/Loading Handling & Animations
The app defines a `UiState` sealed class containing: `Idle`, `Loading`, `Success`, `Empty`, and `Error`.
Transitions between these states use `AnimatedContent` for smooth crossfades. List items are rendered using `animateItem()` and screens transition via standard Compose Navigation slidable specs.

## API Details
- **Base URL**: `https://moodle.itcorner.qzz.io/`
- **Format**: JSON
- **Token Handling**: Passed as a `@Query` parameter in all requests along with `wsfunction`.

## Important Notes
- The provided `wstoken` is used to authenticate requests.
- Images from Moodle API require appending the token to the URL, which is handled automatically inside the Compose `AsyncImage` logic.
- Graceful degradation is used where parameters might be null (e.g., progress bar visibility).
