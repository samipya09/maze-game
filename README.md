# CS 3354 Maze Game

## Custom Feature: Crumbling Floor

Brown tiles are cracked floor. The player can cross each one **only once**: when the player steps off it, it collapses into a wall. Players must plan their route, because they can cut off their own path. If that happens, use **Game > Reset**.

## How to Run

Requires JDK 17 or newer. From the project's root folder `Maze_Game`:

```bash
javac -d out edu/txst/project/*.java
java -cp out edu.txst.project.MazeGUI
```

Choose **Game > Open** and select a level file. Move with the arrow keys.

## How to Test the Feature

1. Open `level2.csv`.
2. Press **Right, Right, Down, Down, Right**. The player is now on a crumbling tile.
3. Press **Right**. The tile just left turns into a wall (dark gray).
4. Press **Left**. The player does not move and the step count stays at 6.
5. Choose **Game > Reset**. The brown tile returns and both counters show 0.

## Level Files

`level2.csv` and `level3.csv` are the two new levels. Each level has 6 rows of 10 values.

| Value | Tile |
|---|---|
| 0 | Floor |
| 1 | Wall |
| 2 | Coin |
| 3 | Crumbling floor |
| 5 | Exit |
| 6 | Player |

## Scoring

`score = (steps * -1) + (coins * 5)`

## Documentation

Open `javadoc/index.html` in a web browser.