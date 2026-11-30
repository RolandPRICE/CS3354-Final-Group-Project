package edu.txst.project;

/**
 * Handles the engine of the game, including movement,
 * win conditions, cells, and obtaining coins
 *
 * @version 1.0
 * @author Roland Price
 * @author Johnny Reed
 * @author James Webb
 * @author albertocahdez
 */
public class GameEngine {
	private Board board;
	private int playerRow;
	private int playerCol;
	private int exitRow;
	private int exitCol;

  private int numCoinsStart;
  private int numCoinsRemaining;

	// Cell Type Constants
  private static final int ICE = 3;
	private static final int FLOOR = 0;
	private static final int WALL = 1;
	private static final int COIN = 2;
	private static final int EXIT = 5;
	private static final int PLAYER = 6;

  /**
   * Constructor for the game engine. Sets
   * the private board to the board paramater,
   * then calls findPlayer(), findExit(), and
   * findCoins().
   *
   * @param board Board for the game
   */
	public GameEngine(Board board) {
		this.board = board;
		findPlayer();
		findExit();
    findCoins();
	}

  /**
   * Checks if the player wins. The player wins if
   * the players row and column coordinates match the
   * exit row and column coordinates.
   *
   * @return Whether the player has won or not
   */
	public boolean playerWins() {
    if(playerRow == exitRow && playerCol == exitCol){
      return true;
    }
    else{
      return false;
    }
	}

  /**
   * Check if the player got a coin. If the player got a coin,
   * then numCoinsRemaining will be less than numCoinsStart. If the
   * player got a coin, then numCoinsStart will be decremented (so
   * the function doesn't activate constantly, as it is called everytime
   * the player moves) and the function will return true. Else, the function
   * returns false.
   *
   * @return If numCoinsRemaining &lt; numCoinsStart (the player got a coin)
   */
  public boolean playerGotCoin(){
    if(numCoinsRemaining < numCoinsStart){
      numCoinsStart--;
      return true;
    }
    return false;
  }

  /**
   * Gets the current coordinates of the player
   */
  private void findPlayer() {
		for (int r = 0; r < 6; r++) {
			for (int c = 0; c < 10; c++) {
				if (board.getCell(r, c) == PLAYER) {
					playerRow = r;
					playerCol = c;
					return;
				}
			}
		}

	}

  /**
   * Gets the current coordinates of the exit
   */
	private void findExit() {
		for (int r = 0; r < 6; r++) {
			for (int c = 0; c < 10; c++) {
				if (board.getCell(r, c) == EXIT) {
					exitRow = r;
					exitCol = c;
					return;
				}
			}
		}
	}

  /**
   * Gets the amount of coins in the level, setting
   * the amounts to numCoinsStart and numCoinsRemaining
   */
  private void findCoins(){
    for (int r = 0; r < 6; r++) {
      for (int c = 0; c < 10; c++) {
        if (board.getCell(r, c) == COIN) {
          numCoinsStart++;
          numCoinsRemaining++;
        }
      }
    }
  }

	/**
	 * Attempts to move the player one tile.
   * If player steps onto ice tile, the player will
   * slide in the direction they moved until the next tile
   * is a non-ice tile. player collects coin if it
   * lands on a coin tile
	 * 
	 * @param dRow Change in row (-1, 0, 1)
	 * @param dCol Change in column (-1, 0, 1)
	 */
	public void movePlayer(int dRow, int dCol) {
		int targetRow = playerRow + dRow;
		int targetCol = playerCol + dCol;
		int targetCell = board.getCell(targetRow, targetCol);

		// Check for Walls or Out of Bounds
		if (targetCell == WALL || targetCell == -1) {
			return; // Movement blocked
		}

		// Move the Player
		// Current position becomes Floor (or Goal if player was standing on one)
		// Note: For simplicity, this engine assumes player replaces the cell.
		// If you want "Player on Goal", you'd add a 6th constant.
		board.setCell(playerRow, playerCol, FLOOR);

		playerRow = targetRow;
    playerCol = targetCol;
// if step on ice, keep sliding in the same direction
    while(board.getCell(playerRow, playerCol) == ICE) {
      int nextRow = playerRow + dRow;
      int nextCol = playerCol + dCol;
      int nextCell = board.getCell(nextRow, nextCol);
      if (nextCell == WALL || nextCell == -1) {
        break; // blocked ahead. stop on this ice tile
      }
    playerRow = nextRow;
    playerCol = nextCol;
    if (nextCell != ICE) {
      break; // reached stopping point
    }
  }

    // Collect a coin if the resting tile is a coin
    if (board.getCell(playerRow, playerCol) == COIN) {
      numCoinsRemaining--;
    }
	  board.setCell(playerRow, playerCol, PLAYER);
  }
}
