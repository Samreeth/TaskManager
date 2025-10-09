# Task Manager

A modern Android task management application built with Jetpack Compose and Room Database. This app allows users to create, manage, and track their tasks with an intuitive Material Design 3 interface.

## Features

-  **Create Tasks** - Add tasks with titles and optional descriptions
-  **Toggle Completion** - Mark tasks as complete/incomplete with animated checkboxes
-  **Delete Tasks** - Long-press on any task to delete it
-  **Statistics** - View task completion statistics with progress indicators
-  **Persistent Storage** - All tasks are saved locally using Room Database
-  **Material Design 3** - Modern UI with dynamic theming support
- **Smooth Animations** - Engaging transitions and interactive elements

## Screenshots
<img width="722" height="1600" alt="image" src="https://github.com/user-attachments/assets/8f7b2d5f-cbfd-4e3c-90c0-6c9421019cf1" />
<img width="722" height="1600" alt="image" src="https://github.com/user-attachments/assets/8bc1b54b-9983-47d5-a1d8-94c669e55d27" />
<img width="722" height="1600" alt="image" src="https://github.com/user-attachments/assets/86078f66-3122-47c2-9075-870d1f49230f" />
<img width="722" height="1600" alt="image" src="https://github.com/user-attachments/assets/bb9960b9-c343-4de0-a47e-4df913d5ca76" />
<img width="722" height="1600" alt="image" src="https://github.com/user-attachments/assets/ea3e6f27-770d-41d2-beaf-d7a316ced2b8" />





## Architecture

This project follows the **MVVM (Model-View-ViewModel)** architecture pattern with the following layers:

### Project Structure

```
com.example.taskmanager/
├── data/
│   ├── local/
│   │   ├── TaskDao.kt          # Room DAO interface
│   │   └── TaskDatabase.kt      # Room database
│   ├── model/
│   │   └── Task.kt              # Task data model
│   └── repository/
│       └── TaskRepository.kt    # Data repository
├── ui/
│   ├── screen/
│   │   └── TaskScreen.kt        # Main UI composables
│   ├── theme/
│   │   ├── Color.kt             # App colors
│   │   ├── Theme.kt             # App theme
│   │   └── Type.kt              # Typography
│   └── viewmodel/
│       ├── TaskViewModel.kt     # Business logic
│       └── TaskViewModelFactory.kt
├── MainActivity.kt              # Entry point
└── TaskManagerApplication.kt    # Application class
```

## Tech Stack

### Core Technologies
- **Kotlin** - Programming language
- **Jetpack Compose** - Modern declarative UI toolkit
- **Material Design 3** - Design system and components

### Architecture Components
- **ViewModel** - Manages UI-related data lifecycle
- **StateFlow** - Reactive state management
- **Coroutines** - Asynchronous programming
- **Room Database** - Local data persistence

### Libraries
- **Room** (2.6.1) - SQLite object mapping
- **Kotlin Coroutines** (1.7.3) - Concurrency
- **Lifecycle ViewModel Compose** (2.7.0) - ViewModel integration
- **Material Icons Extended** (1.6.0) - Icon library

## Requirements

- Android Studio Hedgehog or later
- Android SDK 24 (Android 7.0) or higher
- Kotlin 1.9+
- Gradle 8.0+

## Installation

1. Clone this repository:
```bash
git clone (https://github.com/Samreeth/TaskManager.git)
```
2. Open the project in Android Studio

3. Sync Gradle files and wait for dependencies to download

4. Run the app on an emulator or physical device

## Building

### Debug Build
```bash
./gradlew assembleDebug
```

### Release Build
```bash
./gradlew assembleRelease
```

## Usage

### Adding a Task
1. Tap the **+** floating action button
2. Enter a task title (required)
3. Optionally add a description
4. Tap **Add Task**

### Completing a Task
- Tap the checkbox icon on any task to toggle its completion status

### Deleting a Task
- Long-press on any task to delete it

### Viewing Statistics
1. Tap the **bar chart** floating action button
2. View total tasks, completed tasks, and completion percentage

## Database Schema

### Tasks Table
| Column | Type | Description |
|--------|------|-------------|
| id | INTEGER | Primary key (auto-generated) |
| title | TEXT | Task title |
| description | TEXT | Task description |
| createdTime | INTEGER | Timestamp (milliseconds) |
| isCompleted | INTEGER | Completion status (0/1) |

## Key Features Implementation

### Room Database
- Asynchronous database operations using Coroutines
- Flow-based reactive data updates
- Automatic UI refresh when data changes

### State Management
- `StateFlow` for reactive UI updates
- Centralized state in ViewModel
- Proper error handling and loading states

### UI Components
- Custom animated checkbox with scale animations
- Dialog-based task creation
- Empty state view for better UX
- Statistics dialog with progress indicator

## Testing

The project includes test dependencies for:
- Room testing
- Coroutines testing
- Architecture components testing
- Mockito for unit tests

Run tests:
```bash
./gradlew test
```

## Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

1. Fork the project
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request


## Acknowledgments

- Built with [Jetpack Compose](https://developer.android.com/jetpack/compose)
- Icons from [Material Icons](https://fonts.google.com/icons)
- Inspired by modern task management applications


**Note**: Remember to update the repository URL, contact information, and add screenshots before publishing to GitHub!
