# Android 3D Model Viewer

## Overview

This project is a single-activity Android application that allows users to load and interact with multiple 3D models simultaneously. Users can add multiple `.glb` models to the screen, move them freely, resize their containers, and interact with each model independently through dedicated controls.

The application was developed using Kotlin, Android Views (XML), and MVVM architecture, targeting Android SDK 24 and above.

---

## 3D Library Used

### SceneView

I chose SceneView because it provides a simplified Android integration layer over Google's Filament rendering engine while maintaining good rendering performance.

Reasons for choosing SceneView:

* Native support for `.glb` models.
* Built on top of Filament, which is optimized for mobile 3D rendering.
* Easier implementation compared to working directly with Filament APIs.
* Good performance-to-development-time balance.
* Suitable for rendering multiple 3D models simultaneously.

---

## Architecture

The project follows the MVVM (Model-View-ViewModel) architecture pattern.

### Components

* **View (Activity/UI Layer)**
  Handles user interactions and UI rendering.

* **ViewModel**
  Maintains UI state and business logic.

* **Model Layer**
  Represents the data required for rendering and managing 3D model instances.

This structure improves maintainability, separation of concerns, and scalability.

---

## Features Implemented

* Single Activity application.
* Support for multiple `.glb` models.
* 3–5 bundled sample models.
* Multiple models displayed simultaneously.
* Draggable model containers.
* Resizable model containers using pinch gestures.
* Interaction mode toggle.
* Model rotation using drag gestures in interaction mode.
* Model zoom using pinch gestures in interaction mode.
* Close button to remove models from the screen.
* Clear separation between normal mode and interaction mode.

---

## Performance Optimizations

Performance was treated as a primary requirement during development.

### Optimizations Applied

* Efficient management of model instances.
* Avoided unnecessary UI updates during interactions.
* Lightweight view hierarchy to reduce rendering overhead.
* Local asset loading for faster model initialization.
* Proper cleanup of model resources when removed.
* Limited processing only to the actively interacted model.
* Tested with multiple models loaded simultaneously to ensure smooth performance.

These optimizations help maintain responsiveness even when multiple models are displayed on screen.

---

## Trade-offs

* Focused on core interaction requirements and performance rather than advanced rendering features.
* Used bundled model assets instead of remote downloads to improve loading speed and reliability.
* Prioritized smooth interaction and stability over additional visual enhancements.

---

## Improvements With More Time

Given additional development time, I would further improve:

* Gesture handling smoothness and responsiveness.
* Additional performance profiling on low-end devices.
* Better visual indicators for interaction mode.
* Model caching and memory optimization.
* Enhanced error handling and loading states.
* Support for importing user-selected `.glb` files.
* Automated unit and UI testing.

---

## Known Limitations

* During pinch gestures, a slight visual vibration/jitter can occasionally be noticed while resizing or zooming a model. This does not impact functionality and can be further refined with additional gesture smoothing and optimization.
* Performance may vary depending on the complexity of the loaded 3D models.
* Currently supports bundled `.glb` assets only.

---

## Tech Stack

* Kotlin
* Android Views (XML)
* MVVM Architecture
* SceneView
* Android SDK 24+

---

## Author

Bhagya Sreenivas
