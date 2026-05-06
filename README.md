# Moodle LMS Assignment

Welcome to the Moodle LMS Assignment monorepo. This repository contains two native applications—an Android app and an iOS app—developed to integrate with Moodle REST APIs. Both projects are built with modern mobile development practices, emphasizing clean architecture, elegant user interfaces, and robust error handling.

## Table of Contents
- [Architecture Overview](#architecture-overview)
- [Android Application](#android-application)
- [iOS Application](#ios-application)
- [API Information](#api-information)
- [Features](#features)
- [Setup Instructions](#setup-instructions)
- [Notes on Implementation Decisions](#notes-on-implementation-decisions)

---

## Architecture Overview

Both applications strictly adhere to **Clean Architecture** combined with the **MVVM (Model-View-ViewModel)** design pattern. The project structures are unified across both platforms, divided into distinct layers:
1. **Core**: Contains utilities, base classes, generic networking logic, and common UI states.
2. **Data**: Houses remote data sources (Retrofit/OkHttp for Android, URLSession for iOS), data models (DTOs), and repository implementations.
3. **Domain**: Contains pure business logic, domain entities (`Course`, `CourseSection`, `GradeItem`), UseCases, and repository interfaces.
4. **Presentation**: Contains UI components (Jetpack Compose / SwiftUI) and ViewModels that manage state using reactive patterns (`StateFlow` for Android, `@Published` for iOS).

This architectural symmetry ensures the codebases are maintainable, testable, and conceptually identical across platforms.

---

## Android Application

Located in the [`it_corner_task_andriod`](./it_corner_task_andriod/) directory.

### Tech Stack
- **Language**: Kotlin
- **UI Framework**: Jetpack Compose (Material 3)
- **Concurrency**: Kotlin Coroutines & StateFlow
- **Networking**: Retrofit & OkHttp
- **Architecture**: MVVM + Clean Architecture
- **Image Loading**: Coil
- **Navigation**: Navigation Compose

### Notes on Implementation Decisions (Android)
- **UI States**: Implements a robust `UiState` sealed class (`Idle`, `Loading`, `Success`, `Empty`, `Error`) with `AnimatedContent` for smooth, cross-faded transitions.
- **Graceful Degradation**: Handles missing or malformed data (e.g., progress bar visibility, null images) natively without crashing.
- **Token Injection**: The pre-generated token (`wstoken`) is automatically injected into standard API calls and into `Coil` for authenticated asynchronous image loading.

---

## iOS Application

Located in the [`it_corner_task_ios`](./it_corner_task_ios/) directory.

### Tech Stack
- **Language**: Swift 5.9+
- **UI Framework**: SwiftUI
- **Concurrency**: Swift Concurrency (`async`/`await`)
- **Networking**: Native `URLSession`
- **Architecture**: MVVM + Clean Architecture layering
- **Dependency Injection**: Native Composition Root approach (no third-party containers)

### Notes on Implementation Decisions (iOS)
- **Mapper Pattern**: Utilizes a central mapper layer to strip out embedded HTML from the JSON responses, keeping the UI clean.
- **Token Injection**: Automatically injects authorization tokens directly into image URLs so SwiftUI's `AsyncImage` works natively without complex custom loaders.
- **Reactive State**: ViewModels utilize `@Published` properties to bind reactive UI states directly to the declarative SwiftUI views.
- **Dependency Injection**: Dependencies are resolved via a native Composition Root approach (e.g., inside `RootTabView.swift`), keeping DI lightweight and free from third-party containers.

---

## API Information

Both platforms connect to the same Moodle REST API:
- **Base URL**: `https://moodle.itcorner.qzz.io/`
- **Format**: JSON
- **Token Handling**: Passed as a `wstoken` query parameter. Both apps append the token automatically to standard requests and image fetches.

---

## Features

- **Courses Screen**: View all enrolled courses with dynamic images and smoothly animated progress indicators.
- **Course Details Screen**: Dive deep into course contents/sections with responsive layout structures and slide-in animations.
- **Grades Screen**: Review all graded items, including scores, percentages, and teacher feedback.
- **Modern UI & UX**: Thoughtful typography, soft card elevations, and loading states matching professional educational applications.
- **Robust Error Handling**: Comprehensive fallbacks for offline states, API failures, parsing issues, and empty responses.

---

## Setup Instructions

### For Android
1. Open the `it_corner_task_andriod` folder in **Android Studio** (Koala or newer recommended).
2. Sync the project with Gradle files.
3. Run the app on an emulator or physical device running Android 7.0 (API 24) or higher.
*(Note: Moodle API token and base URL are already configured).*

### For iOS
1. Open `it_corner_task_ios/it_corner_ios/it_corner_ios.xcodeproj` in **Xcode 15** (or newer).
2. Build and Run the project on an iOS Simulator or a physical device running iOS 16+.
*(Note: Network constants and tokens are predefined in the Core domain).*
