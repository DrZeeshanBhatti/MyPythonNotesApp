# MyPythonNotesApp

Developed by Dr. Zeeshan Bhatti

## Overview
`MyPythonNotesApp` (package: `com.drzeeshan.mypythonnotesapp`) is an in-progress Android Studio Java project structuring a Python notes app with SQLite helper (`DBHelper`), model classes (`Chapter`, `Topic`), `RecyclerView` adapters (`ChapterAdapter`, `TopicAdapter`), and scaffolded activity screens.

## Learning Objectives
- Structuring data models (`Chapter`, `Topic`) and `RecyclerView` adapters (`ChapterAdapter`, `TopicAdapter`).
- Implementing a local SQLite database helper (`DBHelper`).
- Designing card-based list item layouts (`item_chapter.xml`, `item_topic.xml`).
- Planning a multi-activity flow (`SplashActivity`, `MainActivity`, `TopicsActivity`, `ViewPdfActivity`).

## Technologies Used
- **Language:** Java (Java 11)
- **UI & Layouts:** XML, `ConstraintLayout`, `RecyclerView` (`1.3.0`), `CardView` (`1.0.0`)
- **Storage:** SQLite (`DBHelper`)
- **AndroidX Libraries:** `appcompat` (1.7.1), `activity` (1.11.0), `constraintlayout` (2.2.1), `recyclerview` (1.3.0), `cardview` (1.0.0)
- **Design:** Material Components (`com.google.android.material:material`)
- **Build System:** Gradle 8.13 (Kotlin DSL) with Android Gradle Plugin 8.11.2
- **Testing Dependencies:** JUnit 4, AndroidX JUnit, Espresso

## Project Features
- Data models: `Chapter.java`, `Topic.java`.
- `RecyclerView` adapters: `ChapterAdapter.java`, `TopicAdapter.java` with `item_chapter.xml` and `item_topic.xml`.
- SQLite helper: `DBHelper.java`.
- Activities: `SplashActivity`, `MainActivity`, `TopicsActivity`, and `ViewPdfActivity` (currently scaffolded with Edge-to-Edge layout setup; PDF assets are not yet bundled).

## Project Structure
```text
MyPythonNotesApp/
├── app/
│   ├── build.gradle.kts
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/drzeeshan/mypythonnotesapp/
│       │   ├── MainActivity.java
│       │   ├── SplashActivity.java
│       │   ├── TopicsActivity.java
│       │   ├── ViewPdfActivity.java
│       │   ├── Chapter.java
│       │   ├── Topic.java
│       │   ├── ChapterAdapter.java
│       │   ├── TopicAdapter.java
│       │   └── DBHelper.java
│       └── res/layout/
│           ├── activity_main.xml
│           ├── activity_splash.xml
│           ├── activity_topics.xml
│           ├── activity_view_pdf.xml
│           ├── item_chapter.xml
│           └── item_topic.xml
├── gradle/
│   ├── libs.versions.toml
│   └── wrapper/
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
├── gradlew
└── gradlew.bat
```

## Requirements
- **Android Studio:** Compatible with AGP 8.11.2 (exact version Not specified in project files)
- **JDK:** Java 11
- **Gradle:** 8.13 (configured via Gradle Wrapper)
- **Android SDK:** `minSdk 24`, `compileSdk 36`, `targetSdk 36`

## How to Run
1. Clone or download this repository.
2. Open **Android Studio** and select **Open**.
3. Choose the `MyPythonNotesApp` folder.
4. Wait for Gradle Sync to finish and run on an emulator or device (API 24+).

## Educational Purpose
This project is an educational example illustrating Android `RecyclerView`, SQLite helper classes, and multi-screen app scaffolding.

## Author
Dr. Zeeshan Bhatti

GitHub:
https://github.com/DrZeeshanBhatti
