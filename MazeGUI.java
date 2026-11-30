package edu.txst.project;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.io.File;

/**
 * GUI for the Maze. Helps to display the maze itself and
 * all of its components, as well as other parts of the GUI such as
 * the step counter, open/reset buttons, etc.
 *
 * @version 1.0
 * @author Roland Price
 * @author Johnny Reed
 * @author James Webb
 * @author albertocahdez
 */
public class MazeGUI extends JFrame {
	private Board originalBoard;
	private Board currentBoard;
	private GameEngine engine;
	private GamePanel gamePanel;
	private InfoPanel infoPanel;
	private JMenuItem resetItem;
	private int stepCounter = 0;
  private int coinCounter = 0;

  /**
   * Constructor for the MazeGUI. Initializes the gamePanel
   * and infoPanel parameters, then adds a keyListener object
   * that is checked anytime the player moves
   */
  public MazeGUI() {
		setTitle("16-Bit Maze");
		setSize(640, 480); // Adjusted for 10x5 grid with scaling
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);

		initMenu();

		infoPanel = new InfoPanel();
		gamePanel = new GamePanel();
		add(infoPanel, BorderLayout.NORTH);
		add(gamePanel, BorderLayout.CENTER);

		// Handle Keyboard Input
		addKeyListener(new KeyAdapter() {
			@Override
			public void keyPressed(KeyEvent e) {
				if (engine == null)
					return;

				switch (e.getKeyCode()) {
					case KeyEvent.VK_UP -> engine.movePlayer(-1, 0);
					case KeyEvent.VK_DOWN -> engine.movePlayer(1, 0);
					case KeyEvent.VK_LEFT -> engine.movePlayer(0, -1);
					case KeyEvent.VK_RIGHT -> engine.movePlayer(0, 1);
				}
				gamePanel.repaint();

        // Increases the step counter whenever the player moves
        infoPanel.setInfoSteps(++stepCounter);

        // Increases the coin counter if the player got a coin
        if(engine.playerGotCoin()){
          infoPanel.setInfoCoins(++coinCounter);
        }

				// Check for victory
				if (engine.playerWins()) {
					JOptionPane.showMessageDialog(MazeGUI.this,
							"Congratulations! You found the exit.\nYour got "
									+ (infoPanel.getInfoSteps() * -1 + infoPanel.getInfoCoins() * 5)
									+ " points",
							"Level Complete", JOptionPane.INFORMATION_MESSAGE);

					// Optional: Disable engine to prevent movement after win
					engine = null;
					resetItem.setEnabled(false);
				}
			}
		});
	}

  /**
   * Initializes the menu, adding the "Game", "Open", and
   * "Reset" options in the top bar
   */
  private void initMenu() {
		JMenuBar menuBar = new JMenuBar();
		JMenu gameMenu = new JMenu("Game");

		JMenuItem openItem = new JMenuItem("Open");
		resetItem = new JMenuItem("Reset");
		resetItem.setEnabled(false); // Disabled by default

		openItem.addActionListener(e -> openFile());
		resetItem.addActionListener(e -> resetGame());

		gameMenu.add(openItem);
		gameMenu.add(resetItem);
		menuBar.add(gameMenu);
		setJMenuBar(menuBar);
	}

  /**
   * Opens up a file for a game level. if it is a valid file,
   * then the originalBoard is updated, the currentBoard clones it,
   * and the engine is updated to contain the currentBoard. The step
   * and coin counters are also reset to 0.
   */
  private void openFile() {
		JFileChooser fileChooser = new JFileChooser(System.getProperty("user.dir"));
		int result = fileChooser.showOpenDialog(this);

		if (result == JFileChooser.APPROVE_OPTION) {
			File selectedFile = fileChooser.getSelectedFile();
			CSVBoardLoader loader = new CSVBoardLoader();

			// Load and Store
			originalBoard = loader.load(selectedFile.getAbsolutePath());
			currentBoard = originalBoard.clone();
			engine = new GameEngine(currentBoard);

			resetItem.setEnabled(true);
			gamePanel.setBoard(currentBoard);
			gamePanel.repaint();

      // Reset step and coin counters
      stepCounter = 0;
      infoPanel.setInfoSteps(stepCounter);
      coinCounter = 0;
      infoPanel.setInfoCoins(coinCounter);
		}
	}

  /**
   * Resets the game, changing it back to how the board looked
   * at the beginning of gameplay. Also resets the step and coin
   * counters to 0.
   */
  private void resetGame() {
		if (originalBoard != null) {
			currentBoard = originalBoard.clone();
			engine = new GameEngine(currentBoard);
			gamePanel.setBoard(currentBoard);
			gamePanel.repaint();

      // Reset steps & coins in the step counter
      stepCounter = 0;
      infoPanel.setInfoSteps(stepCounter);
      coinCounter = 0;
      infoPanel.setInfoCoins(coinCounter);
		}
	}

	/**
   * Inner class the for the information panel. Contains methods
   * for updating and getting the coin and step counters.
   *
   * @version 1.0
   * @author Roland Price
   * @author Johnny Reed
   * @author James Webb
   * @author albertocahdez
	 */
	private class InfoPanel extends JPanel {
		private JLabel infoSteps;
		private JLabel infoCoins;

		public InfoPanel() {
			this.setLayout(new FlowLayout());
			this.add(new JLabel("Steps: "));
			// infoRemainingSteps is a label which value can be changed using its method
			// called
			// setText
			infoSteps = new JLabel("0");
			this.add(infoSteps);
			this.add(new JLabel("Coins: "));
			// infoCoins is a label which value can be changed using its method called
			// setText
			infoCoins = new JLabel("0");
			this.add(infoCoins);
		}

		public void setInfoSteps(int remainingSteps) {
			this.infoSteps.setText(Integer.toString(remainingSteps));
		}

		public int getInfoSteps() {
			return Integer.parseInt(this.infoSteps.getText());
		}

		public void setInfoCoins(int infoCoins) {
			this.infoCoins.setText(Integer.toString(infoCoins));
		}

		public int getInfoCoins() {
			return Integer.parseInt(this.infoCoins.getText());
		}
	}

  /**
   * Inner class for custom rendering.
   *
   * @author Roland Price
   * @author Johnny Reed
   * @author James Webb
   * @author albertocahdez
   */
	private class GamePanel extends JPanel {
		private Board board;
		private final int TILE_SIZE = 64; // Scale up for visibility

		public void setBoard(Board board) {
			this.board = board;
		}

		@Override
		protected void paintComponent(Graphics g) {
			super.paintComponent(g);
			if (board == null)
				return;

			for (int r = 0; r < 6; r++) {
				for (int c = 0; c < 10; c++) {
					int cell = board.getCell(r, c);
					drawTile(g, cell, c * TILE_SIZE, r * TILE_SIZE);
				}
			}
		}

		private void drawTile(Graphics g, int type, int x, int y) {
			// Placeholder colors until you link the sprite loading logic
			switch (type) {
				case 0 -> g.setColor(Color.LIGHT_GRAY); // Floor
				case 1 -> g.setColor(Color.DARK_GRAY); // Wall
				case 2 -> g.setColor(Color.YELLOW); // Coin
				case 3 -> g.setColor(Color.CYAN); // ice
				case 5 -> g.setColor(Color.MAGENTA); // Exit
				case 6 -> g.setColor(Color.BLUE); // Player
				default -> g.setColor(Color.BLACK);
			}
			g.fillRect(x, y, TILE_SIZE, TILE_SIZE);
			g.setColor(Color.WHITE);
			g.drawRect(x, y, TILE_SIZE, TILE_SIZE); // Grid lines
		}
	}

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> new MazeGUI().setVisible(true));
	}
}
