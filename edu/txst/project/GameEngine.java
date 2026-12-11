package edu.txst.project;

/**
 * Controls the rules of the maze game: player movement, coin collection,
 * crumbling floors, win detection and scoring.
 */
public class GameEngine {
	private Board board;
	private int playerRow;
	private int playerCol;
	private int exitRow;
	private int exitCol;
	private int coins;
	private boolean onCrumblingFloor;

	// Cell Type Constants
	private static final int FLOOR = 0;
	private static final int WALL = 1;
	private static final int COIN = 2;
	private static final int CRUMBLING = 3;
	private static final int EXIT = 5;
	private static final int PLAYER = 6;

	/**
	 * Creates a game engine for a board and locates the player and the exit.
	 *
	 * @param board the board to play on
	 */
	public GameEngine(Board board) {
		this.board = board;
		findPlayer();
		findExit();
	}

	/**
	 * Checks whether the player has reached the exit.
	 *
	 * @return true if the player is on the exit, false otherwise
	 */
	public boolean playerWins() {
		return playerRow == exitRow && playerCol == exitCol;
	}

	/**
	 * Gets the number of coins collected.
	 *
	 * @return the coin count
	 */
	public int getCoins() {
		return coins;
	}

	/**
	 * Calculates the score as (steps * -1) + (coins * 5).
	 *
	 * @return the current score
	 */
	public int getScore() {
		return (board.stepCounter.getSteps() * -1) + (coins * 5);
	}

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
	 * Attempts to move the player. Moves into walls or off the board are ignored.
	 * A crumbling floor tile becomes a wall after the player leaves it.
	 *
	 * @param dRow change in row (-1, 0, 1)
	 * @param dCol change in column (-1, 0, 1)
	 */
	public void movePlayer(int dRow, int dCol) {
		int targetRow = playerRow + dRow;
		int targetCol = playerCol + dCol;
		int targetCell = board.getCell(targetRow, targetCol);

		// Check for Walls or Out of Bounds
		if (targetCell == WALL || targetCell == -1) {
			return; // Movement blocked
		}

		// Collect a coin
		if (targetCell == COIN) {
			coins++;
		}

		// Move the Player
		// A crumbling tile collapses into a wall once the player leaves it
		board.setCell(playerRow, playerCol, onCrumblingFloor ? WALL : FLOOR);

		// Remember what the player is now standing on
		onCrumblingFloor = (targetCell == CRUMBLING);

		playerRow = targetRow;
		playerCol = targetCol;
		board.setCell(playerRow, playerCol, PLAYER);
		board.stepCounter.increaseSteps();
	}
}