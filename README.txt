Team 8 - 16-Bit Maze
Roland Price, Johnny Reed, James Webb

Custom Feature: Ice Tile

Our feature is an ice tile. It looks like a cyan (light blue) square.
When the player moves onto ice, the player keeps sliding in that same
direction until it hits a wall, reaches the edge of the board, or lands
on a normal tile. If the player stops on a coin, the coin is collected.

How to test:

1. Compile the code:
   javac -d out *.java

2. Run the game:
   java -cp out edu.txst.project.MazeGUI

3. Click Game, then Open, and choose a level file. level2.csv and
   level3.csv both have ice tiles. level3.csv has the most.

4. Move with the arrow keys. Walk into a cyan tile and the player slides.

You need Java 14 or newer to run the game.
