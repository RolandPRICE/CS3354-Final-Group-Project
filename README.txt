CS3354 Final Group Project - 16-Bit Maze
Team 8: Roland Price, Johnny Reed, James Webb

====================================================
CUSTOM FEATURE: ICE TILE (SLIDE)
====================================================

Our team's unique feature is an ice tile that makes the player slide.

Tile value: 3 (shown in cyan on the board).

Behavior:
When the player steps onto an ice tile, the player keeps sliding in the
same direction across consecutive ice tiles. The slide stops when:
  - the next tile is a wall or the edge of the board (the player stops on
    the last ice tile), or
  - the player reaches a non-ice tile such as floor, a coin, or the exit
    (the player stops on that tile).

A coin is collected only on the tile the player comes to rest on, so a move
collects at most one coin, which keeps the on-screen coin counter correct.

Cell value reference:
  0 = floor (light gray)
  1 = wall (dark gray)
  2 = coin (yellow)
  3 = ice (cyan)      <-- our feature
  5 = exit (magenta)
  6 = player (blue)

====================================================
HOW TO TEST
====================================================

Requires JDK 14 or newer (the code uses arrow-style switch statements).

1. From the project folder, compile:
     javac -d out *.java

2. Run the game:
     java -cp out edu.txst.project.MazeGUI

3. In the window, choose Game > Open and pick a level .csv file.
   level2.csv and level3.csv both contain ice tiles. level3.csv is
   mostly ice and is the best level to see the slide.

4. Move the player with the arrow keys. Walk into a cyan ice tile and the
   player will slide in that direction until it hits a wall, the edge, or
   solid ground.

Things to check:
  - Slide in all four directions across the cyan ice.
  - Slide into a wall and confirm the player stops on the last ice tile.
  - Slide into a yellow coin and confirm the Coins counter goes up by 1.
  - Reach the magenta exit and confirm the win dialog shows the score.
    Score = steps * -1 + coins * 5.

====================================================
NOTES
====================================================

Step counting: each arrow key press counts as one step, no matter how far
the player slides on that press.

Known simplification: when the player leaves a tile, that tile becomes
floor, because the engine does not track what was underneath the player.
So an ice tile the player comes to rest on turns to floor after the player
moves off it. Ice tiles the player only slides across stay intact. This
matches the same limitation the starter code already had with the exit
tile, and it does not affect scoring or winning.
