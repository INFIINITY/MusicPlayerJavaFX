# 🎵 MusicPlayerJavaFX

![Java](https://img.shields.io/badge/Java-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![JavaFX](https://img.shields.io/badge/JavaFX-22-1a1b27?style=flat-square)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=flat-square&logo=apachemaven&logoColor=white)
![Deezer API](https://img.shields.io/badge/Deezer%20API-A238FF?style=flat-square&logo=deezer&logoColor=white)

Desktop music player built with **JavaFX**. It searches tracks through the **Deezer API** (via RapidAPI) and plays 30-second previews.

## ✨ Features

- Search tracks by title or artist
- Result list with title and artist name
- Play / stop the track preview (JavaFX Media)
- Font Awesome icons (Ikonli) and ControlsFX
- JSON parsing with Gson, HTTP with OkHttp

## 🧩 Tech stack

| Part | Library |
|---|---|
| UI | JavaFX 22 (controls, FXML, media), ControlsFX, Ikonli + Font Awesome |
| HTTP | OkHttp 4 |
| JSON | Gson |
| Build | Maven (wrapper included) |

## 🚀 Running

1. Get a free key for the [Deezer API on RapidAPI](https://rapidapi.com/deezerdevs/api/deezer-1).
2. Set it as an environment variable:
   ```powershell
   $env:RAPIDAPI_KEY = "your-key"
   ```
3. Start the app:
   ```powershell
   ./mvnw javafx:run
   ```

## 📁 Structure

```
src/main/java/infinity/reborn/musicplayerjavafx/
├── Main.java                  # application entry point
├── MusicPlayerController.java # search, result list, preview playback
├── DeezerService.java         # Deezer API calls (OkHttp)
└── Track.java                 # track model (Gson)
src/main/resources/.../musicplayer-view.fxml   # UI layout
```

---

<sub>Project by [Patrixon](https://github.com/INFIINITY).</sub>
