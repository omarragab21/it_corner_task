# Moodle LMS Native Mobile Assignment

Welcome to the **Moodle LMS Native Mobile Assignment** monorepo.

This repository contains two native mobile applications developed as part of the **Native Mobile Developer** technical assignment.

The project includes:

- **Android App** built with Kotlin and Jetpack Compose
- **iOS App** built with Swift and SwiftUI

Both applications integrate with Moodle REST APIs and follow modern mobile development practices, focusing on clean architecture, native UI quality, consistent structure, and robust state/error handling.

---

## Table of Contents

- [Project Overview](#project-overview)
- [Repository Structure](#repository-structure)
- [Architecture Overview](#architecture-overview)
- [Android Application](#android-application)
- [iOS Application](#ios-application)
- [API Information](#api-information)
- [Moodle API Functions](#moodle-api-functions)
- [Features](#features)
- [State Handling](#state-handling)
- [Error Handling](#error-handling)
- [Setup Instructions](#setup-instructions)
- [Implementation Decisions](#implementation-decisions)
- [Future Improvements](#future-improvements)
- [Author](#author)

---

## Project Overview

The objective of this assignment is to build a small native Moodle mobile application for both platforms:

- Android using Jetpack Compose
- iOS using SwiftUI

The application retrieves and displays:

1. Enrolled courses
2. Course details / course sections
3. User grades

The focus of the implementation is not to replicate the full Moodle app, but to demonstrate:

- Native Android and iOS development skills
- Moodle REST API integration
- Clean Architecture with MVVM
- Clean and maintainable code
- Modern native UI
- Loading, success, empty, and error states
- Consistent structure across both platforms

---

## Repository Structure

```text
it_corner_task/
├── it_corner_task_android/
│   └── Native Android application
│
├── it_corner_task_ios/
│   └── Native iOS application
│
└── README.md