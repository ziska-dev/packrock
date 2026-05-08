# 🏕️ Packrock 🎸
A Kotlin Multiplatform festival packing list app — born from the chaos of preparing for Rock im Park.

## What is this?

Packrock is a simple, offline-first checklist app for Android and iOS. It started as a personal festival packing list and grew into a small KMP learning project. You can manage multiple packing lists (one per trip/festival/year), organize items into categories, check things off, and add personal notes.

## Planned Feature Set

- 📋 Multiple packing lists (e.g. "Rock im Park 2025", "Rock im Park 2026")
- 🗂️ Customizable categories per list
- ✅ Check items off — state is saved locally per device
- ➕ Add, remove, and reorder items and categories
- 🏷️ Badges for must-haves and tips
- 📝 Personal notes per item
- 📤 Export & import lists — share with friends without any server
- 📱 Android + iOS, fully offline

## Tech Stack

| What         | How |
|--------------|---|
| Language     | Kotlin |
| Approach     | Kotlin Multiplatform (KMP) |
| Architecture | MVVM + Repository Pattern |
| UI           | Compose Multiplatform |
| Database     | SQLDelight 2.x |
| Persistence  | Local SQLite per device |

## Project Structure

```
composeApp/
  commonMain/       # Shared business logic, DB schema, ViewModels
  androidMain/      # Android-specific driver + entry point
  iosMain/          # iOS-specific driver
iosApp/             # iOS app entry point (SwiftUI shell)
```

## Status

🚧 Work in progress — personal learning project.