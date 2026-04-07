# Tron Game (Java Swing)

## Overview

This project is a **Java Swing implementation of a Tron-style light cycle game** for two players.

The game is played from a **top-down view**, where each player controls a light motorcycle that continuously moves and leaves a glowing trail behind. The goal is to survive longer than the opponent.

A player loses if:

- they hit the boundary of the level
- they hit a wall
- they collide with a light trail
- both players collide at the same coordinate, resulting in a draw

The game supports:

- custom player names
- custom trail colors
- selectable levels
- restart option
- SQLite highscore storage
- Top 10 highscore display

This project demonstrates GUI programming, game loops, collision detection, keyboard input handling, file parsing, and database integration.

---

## Features

- Two-player Tron-style gameplay
- Real-time movement and trail rendering
- Keyboard controls:
  - Player 1 → `W A S D`
  - Player 2 → Arrow keys
- Custom player names before game start
- Custom trail colors
- Level selection from multiple level files
- Collision detection:
  - border
  - walls
  - trails
  - simultaneous collision
- Timer and status display
- Restart option
- Highscore table (Top 10)
- SQLite database integration
- Automatic database creation if missing

---

## Game Rules

### Players
Two players compete against each other using light motorcycles.

### Movement
- The motorcycles move continuously
- Each player controls direction using keyboard input
- Reversing direction is forbidden

### Trail
- Each movement step leaves a light trail behind
- Trails remain on the board and act as obstacles

### Losing Conditions
A player loses if:
- they hit the game boundary
- they hit a wall
- they hit a trail

If both players collide at the same coordinate, the result is a draw.

### Winner Tracking
At the end of the game:
- the winner’s score is incremented in the database
- if the winner does not exist in the database, a new row is inserted

---

## Controls

### Player 1
- `W` → Up
- `A` → Left
- `S` → Down
- `D` → Right

### Player 2
- `↑` → Up
- `←` → Left
- `↓` → Down
- `→` → Right

---

## Screenshots

### Main Game UI
![Main UI](screenshots/main-ui.png)

### Start Dialog
![Start Dialog](screenshots/start-dialog.png)

### Gameplay
![Gameplay](screenshots/gameplay.png)

### Highscores
![win-screen](screenshots/win-screen.png)

### Game Over
![Game Over](screenshots/game-over.png)

---

## Project Structure

```
tron-game-java
│
├── TronGame/
│   ├── src/
│   │   └── trongame/
│   │       ├── CollisionEngine.java
│   │       ├── DBManager.java
│   │       ├── Direction.java
│   │       ├── GameFrame.java
│   │       ├── GameFrame.form
│   │       ├── GameLoop.java
│   │       ├── GamePanel.java
│   │       ├── Level.java
│   │       ├── LevelLoader.java
│   │       ├── LightCycleTrail.java
│   │       ├── Player.java
│   │       ├── StartDialog.java
│   │       └── TronGame.java
│   ├── levels/
│   │   ├── level1.txt
│   │   ├── level2.txt
│   │   ├── ...
│   │   └── level10.txt
│   ├── test/
│   │   └── testcases/
│   │       └── TestTron.java
│   ├── build.xml
│   └── manifest.mf
│
├── documentation.pdf
├── documentation.docx
├── Design_Diagram.drawio
├── screenshots/
│   ├── main-ui.png
│   ├── start-dialog.png
│   ├── gameplay.png
│   ├── win-screen.png
│   └── game-over.png
├── README.md
└── .gitignore
```

---

## Main Components

### `TronGame.java`

Application entry point.

### `GameFrame.java`

Main application window and UI coordination.

### `GamePanel.java`

Renders the game area, players, trails, and walls.

### `GameLoop.java`

Controls real-time updates and timing.

### `CollisionEngine.java`

Handles collision detection between players, walls, boundaries, and trails.

### `Player.java`

Stores player state such as name, direction, position, and trail color.

### `LightCycleTrail.java`

Represents trail segments left behind by players.

### `Level.java`

Stores level data such as dimensions and walls.

### `LevelLoader.java`

Loads level definitions from text files.

### `DBManager.java`

Handles SQLite database creation, inserts, updates, and Top 10 highscore queries.

### `StartDialog.java`

Collects player names, colors, and level settings before the game starts.

### `Direction.java`

Represents movement directions.

---

## Level Format

The game reads levels from text files.

Example format:

```
WIDTH 800
HEIGHT 600
WALL 100 100 300 120
WALL 400 200 420 500
```

### Rules

* `WIDTH n`
* `HEIGHT n`
* `WALL x1 y1 x2 y2`

The wall thickness should be large enough for collision detection.

---

## Database

The game uses an SQLite database:

```
tron.db
```

Table structure:

```
CREATE TABLE highscores(
    name TEXT PRIMARY KEY,
    wins INTEGER NOT NULL
)
```

### Behavior

* the database is created automatically if it does not exist
* after game over:

  * winner’s wins are incremented
  * player is inserted if not already present
* Top 10 players can be displayed from the menu

---

## Menu / UI Actions

The application includes:

* Start Game
* Restart
* Pause
* Exit
* Show Highscores
* How to Play

---

## Testing

The project includes tests in several categories:

### Initialization Tests

* player creation
* default positions
* default directions
* empty grid setup
* timer initialization

### Movement Tests

* direction changes
* movement updates
* pause behavior

### Trail Tests

* trail creation
* trail colors

### Collision Tests

* border collision
* trail collision
* simultaneous collision
* wall collision

### Winner Calculation Tests

* winner determination after collisions

### Timer Tests

* timer increment
* timer stop on game over

### Database Tests

* automatic DB creation
* new player insertion

### Level Loading Tests

* correct parsing of level files

---

## How to Run

This project was created in **NetBeans**.

### Option 1 — Run in NetBeans

1. Open the `TronGame` project in NetBeans
2. Make sure the SQLite JDBC JAR is available in the project libraries
3. Build and run the project

### Option 2 — Run from command line

Compile and run with the SQLite JDBC dependency in the classpath.

Because this project depends on Swing UI and SQLite, using NetBeans is the easiest option.

---

## Dependencies

This project uses:

* Java
* Java Swing
* SQLite
* `sqlite-jdbc-3.51.0.0.jar`

If needed, add the JDBC JAR to the project libraries in NetBeans.

---

## Concepts Demonstrated

This project demonstrates:

* Java Swing GUI programming
* event-driven input handling
* real-time game loop design
* collision detection
* file-based level loading
* SQLite database integration
* menu/dialog handling
* testable game architecture

---

## Documentation

This repository also includes:

* **documentation.pdf** — system analysis, requirements, tests, and design
* **documentation.docx** — editable documentation
* **Design_Diagram.drawio** — design diagram source

---

## Educational Purpose

This project was developed as an academic assignment to practice:

* game development fundamentals
* GUI programming
* keyboard-based interaction
* collision systems
* persistence with a database
* structured software design

---

## Author

Jafar Hasanli
Computer Science Student
Eötvös Loránd University (ELTE)