# AndroidUnityEmbedded

This project demonstrates how to embed Unity content within a native Android application and establish bidirectional communication between Unity and Android.

## Project Overview

This Android application embeds a Unity experience within a Fragment and provides a communication bridge between the Unity and Android environments. The user can send messages from the Android UI to Unity, and Unity can send data back to be displayed in the Android UI.

## Key Features

- Unity content embedded in a Fragment via `UnityPlayerFragment`
- Bidirectional communication between Unity and Android
- UI controls to send text to Unity
- Display area for receiving text from Unity

## Technical Implementation

### Architecture

The project consists of several key components:

1. **MainActivity**: Main Android activity that hosts the UI and manages the communication lifecycle
2. **UnityPlayerFragment**: Fragment that embeds the Unity player and handles its lifecycle events
3. **CommunicationManager**: Singleton object that facilitates bidirectional communication between Unity and Android

### Communication System

- Android sends messages to Unity via `UnityPlayer.UnitySendMessage`
- Unity sends data to Android by calling the static `commandFromUnity` method in `CommunicationManager`

## Setup

1. This project requires the Unity Embedded AAR file (`unity_embedded.aar`) in the `./libs/` directory
2. Unity project must include a GameObject named "AndroidBridge" that can receive messages via the "ReceiveMessage" method

## Screenshots

<img src="https://github.com/user-attachments/assets/dba9c1b7-960b-47cc-9b80-ac7d97e0b13d" width="300">

## Requirements

- Android SDK 30+
- Unity 6.0 or newer (with Android export support)

## License

This project is licensed under the Apache License 2.0.  
See the [LICENSE](LICENSE) file for more details.

```
Copyright © 2024 Vladislav Smirnov

Licensed under the Apache License, Version 2.0 (the "License");
you may not use this file except in compliance with the License.
You may obtain a copy of the License at

    http://www.apache.org/licenses/LICENSE-2.0

Unless required by applicable law or agreed to in writing, software
distributed under the License is distributed on an "AS IS" BASIS,
WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
See the License for the specific language governing permissions and
limitations under the License.
```
