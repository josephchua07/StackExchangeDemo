# StackExchange Demo

An Android app that searches for StackExchange users and displays their profiles.

## Features

- Search users by name via the StackExchange API
- Displays up to 20 results sorted alphabetically, with username and reputation
- Tap a user to view their full profile: avatar, name, reputation, location, and join date

## Tech Stack

Kotlin, Jetpack Compose, Material3, MVI, Coroutines, Flows, Retrofit, OkHttp, Coil, Koin, Navigation Compose, ViewModel

## API

Uses the StackExchange API v2.3. The API key and base URL are defined in `data/remote/ApiConstants.kt`.

## Building

Requires Android Studio with Android SDK 36.

Run `./gradlew lint test assembleDebug` to build.