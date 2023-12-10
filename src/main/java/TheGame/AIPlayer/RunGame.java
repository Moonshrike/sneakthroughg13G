package TheGame.AIPlayer;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

import TheGame.AIPlayer.MonteCarloTreeSearch.Node;


public class RunGame {

    private int[][] board;


    public RunGame() {
        // Initialize the board in the constructor or another initialization method
        this.board = initializeBoard();
    }


    private int[][] initializeBoard() {
        // Initialize and return the board array with your desired initial state
        return new int[][] {
            {-1, -1, -1, -1, -1, -1, -1, -1},
            {-1, -1, -1, -1, -1, -1, -1, -1},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {1, 1, 1, 1, 1, 1, 1, 1},
            {1, 1, 1, 1, 1, 1, 1, 1}
        };
    }

    public static void main(String[] args) {
        //simulateGame();

        int[][] board = {
            {-1, -1, -1, -1, -1, -1, -1, -1},
            {-1, -1, -1, -1, -1, -1, -1, -1},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {1, 1, 1, 1, 1, 1, 1, 1},
            {1, 1, 1, 1, 1, 1, 1, 1}
        }; 

        Board gameBoard = new Board(board); 

        simulateGame(gameBoard); 
    }



    public static void simulateGame(Board gameBoard) {
        int[][] board = gameBoard.getBoardState();
        RunGame game = new RunGame();
        boolean playerOne = true; // Flag to determine player's turn
    
        while (true) {
            int currentPlayer = playerOne ? 1 : -1; // Set current player
    
            // Check for available moves for the current player
            int[][] newBoardState = game.chooseRandomMove(currentPlayer);
    
            // Set the new board state if a valid move is available
            if (!Arrays.deepEquals(newBoardState, board)) {
                gameBoard.setBoardState(newBoardState); // Update the board via gameBoard object
                board = newBoardState; // Update the local board
    
                // Print the board state to track changes (for debugging purposes)
                printBoard(board);
    
                // Introduce a delay between moves (adjust milliseconds as needed)
                wait(1000); // Add a 1-second delay
    
                // Check for game termination after a valid move
                int gameResult = game.gameTerminate();
                if (gameResult != 0) {
                    System.out.println("Game Over! Winner: " + (gameResult == 1 ? "Black" : "White"));
                    break; // Exit the game loop
                }
    
                // Toggle the player turn for the next round
                playerOne = !playerOne;
            } else {
                // No valid moves for the current player, game ends
                int gameResult = game.gameTerminate();
                if (gameResult != 0) {
                    System.out.println("Game Over! Winner: " + (gameResult == 1 ? "Black" : "White"));
                    break; // Exit the game loop
                }
    
                // Toggle the player turn for the next round
                playerOne = !playerOne;
            }
        }
    }
    


    public static void printBoard(int[][] board) {
        for (int[] row : board) {
            System.out.println(Arrays.toString(row));
        }
    }
    

    public int gameTerminate() {
        int numRows = board.length;
        int numCols = board[0].length;

        // Check if any white pawn reached row 0
        for (int col = 0; col < numCols; col++) {
            if (board[0][col] == 1) {
                return -1; // White player wins
            }
            
        }

        // Check if any black pawn reached row numRows - 1
        for (int col = 0; col < numCols; col++) {
            if (board[numRows - 1][col] == -1) {
                return 1; // Black player wins
            }
            
        }

        return 0;
    }



    public boolean isValidMove(int startX, int startY, int endX, int endY, int player) {
        // Check if the end position is within bounds
        if (endX < 0 || endX >= board.length || endY < 0 || endY >= board[0].length) {
            return false;
        }
    
        // Check if the end position is empty
        if (board[endX][endY] != 0) {
            return false;
        }
    
        int direction = (player == 1) ? -1 : 1;
    
        // For the white pawns (player = 1) - moving up
        if (player == 1) {
            if (endX == startX + direction && (endY == startY || endY == startY - 1 || endY == startY + 1)) {
                return true; // Valid moves for white pawns without capturing
            } else if (endX == startX + direction && (endY == startY - 1 || endY == startY + 1)) {
                // Valid capturing move for white pawns
                return board[endX][endY] == -1; // Capture opponent's pawn
            }
        }
        // For the black pawns (player = -1) - moving down
        else if (player == -1) {
            if (endX == startX + direction && (endY == startY || endY == startY - 1 || endY == startY + 1)) {
                return true; // Valid moves for black pawns without capturing
            } else if (endX == startX + direction && (endY == startY - 1 || endY == startY + 1)) {
                // Valid capturing move for black pawns
                return board[endX][endY] == 1; // Capture opponent's pawn
            }
        }
    
        return false;
    }


    


    public int[][] generateNewState(int startX, int startY, int endX, int endY) {
        int[][] newBoard = new int[board.length][board[0].length];
        for (int i = 0; i < board.length; i++) {
            System.arraycopy(board[i], 0, newBoard[i], 0, board[i].length);
        }
    
        if (startX >= 0 && startX < board.length && startY >= 0 && startY < board[0].length &&
            endX >= 0 && endX < board.length && endY >= 0 && endY < board[0].length) {
            newBoard[endX][endY] = newBoard[startX][startY];
            newBoard[startX][startY] = 0; // Clear the start position
        } else {
            System.out.println("Invalid move attempted. Out of bounds.");
        }
    
        return newBoard;
    }
    



    public int[][] chooseRandomMove(int player) {
        List<int[]> validMoves = new ArrayList<>();
        int direction = (player == 1) ? -1 : 1; // Determine the direction for the player
    
        // Find all valid moves for the player
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (board[i][j] == player) {
                    // Check adjacent positions for valid moves based on player's direction
                    if (isValidMove(i, j, i + direction, j, player)) {
                        validMoves.add(new int[]{i, j, i + direction, j});
                    }
                    if (isValidMove(i, j, i + direction, j - 1, player)) {
                        validMoves.add(new int[]{i, j, i + direction, j - 1});
                    }
                    if (isValidMove(i, j, i + direction, j + 1, player)) {
                        validMoves.add(new int[]{i, j, i + direction, j + 1});
                    }
                }
            }
        }
    
        if (!validMoves.isEmpty()) {
            Random random = new Random();
            int[] randomMove = validMoves.get(random.nextInt(validMoves.size()));
    
            int startX = randomMove[0];
            int startY = randomMove[1];
            int endX = randomMove[2];
            int endY = randomMove[3];
    
            if (isValidMove(startX, startY, endX, endY, player)) {
                // Make the selected move and update the board if it's valid
                int[][] newBoardState = generateNewState(startX, startY, endX, endY);
                board = newBoardState; // Update the board with the new state
                return newBoardState;
            } else {
                System.out.println("Invalid move attempted.");
            }
        }
    
        return board; // Return current board if no valid moves available
    }
    
    
    public int[] getMoveFromNodes(Node rootNode, Node optimalNode) {
        // Find the move associated with the optimal node
        for (int i = 0; i < rootNode.childNodes.size(); i++) {
            if (rootNode.childNodes.get(i) == optimalNode) {
                return Arrays.copyOf(rootNode.boardState[i], rootNode.boardState[i].length);
            }
        }
        return null;
    }
    


    public static void wait(int milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt(); // Set the interrupt flag
            System.out.println("Thread was interrupted, Failed to complete operation");
        }
    }


}