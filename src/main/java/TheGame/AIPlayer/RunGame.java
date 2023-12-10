
package TheGame.AIPlayer;


import java.util.ArrayList;
import java.util.List;
import java.util.Random;



public class RunGame {

    
    private int[][] board;
    private Board boardPanel;

    public RunGame(int[][] board) {
        this.board = board;
        this.boardPanel = new Board(board);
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

        // For the white pawns (player = 1)
        if (player == 1) {
            if (endX == startX - 1 && endY == startY) {
                return true; // White pawns can move up (decrease row index)
            }
            return (endX == startX - 1 && (endY == startY - 1 || endY == startY + 1)); // Diagonally left-up or diagonally right-up
        }
        // For the black pawns (player = -1)
        else if (player == -1) {
            if (endX == startX + 1 && endY == startY) {
                return true; // Black pawns can move down (increase row index)
            }
            return (endX == startX + 1 && (endY == startY - 1 || endY == startY + 1)); // Diagonally left-up or diagonally right-up
        }

        return false;
    }

    public int[][] generateNewState(int startX, int startY, int endX, int endY) {
        int[][] newBoard = new int[board.length][board[0].length];
        for (int i = 0; i < board.length; i++) {
            System.arraycopy(board[i], 0, newBoard[i], 0, board[i].length);
        }

        newBoard[endX][endY] = newBoard[startX][startY];
        newBoard[startX][startY] = 0; // Clear the start position

        return newBoard;
    }

    public int gameTerminate() {
        int numRows = board.length;
        int numCols = board[0].length;

        // Check if any white pawn reached row 0
        for (int col = 0; col < numCols; col++) {
            if (board[0][col] == 1) {
                return 1;
            }
        }

        // Check if any black pawn reached row numRows - 1
        for (int col = 0; col < numCols; col++) {
            if (board[numRows - 1][col] == -1) {
                return 2;
            }
        }

        return 0;
    }

    public int[][] chooseRandomMove(int player) {
        List<int[]> validMoves = new ArrayList<>();

        // Find all valid moves for the player
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (board[i][j] == player) {
                    // Check adjacent positions for valid moves
                    if (isValidMove(i, j, i - 1, j, player)) {
                        validMoves.add(new int[]{i, j, i - 1, j});
                    }
                    if (isValidMove(i, j, i - 1, j - 1, player)) {
                        validMoves.add(new int[]{i, j, i - 1, j - 1});
                    }
                    if (isValidMove(i, j, i - 1, j + 1, player)) {
                        validMoves.add(new int[]{i, j, i - 1, j + 1});
                    }
                }
            }
        }

        if (!validMoves.isEmpty()) {
            // Choose a random valid move
            Random random = new Random();
            int[] randomMove = validMoves.get(random.nextInt(validMoves.size()));
            return generateNewState(randomMove[0], randomMove[1], randomMove[2], randomMove[3]);
        }

        return board; // Return current board if no valid moves available
    }

    public int[][] getBoardState() {
        return board;
    }

  public void setBoardState(int[][] newBoardState) {
        this.board = newBoardState;
        boardPanel.setBoardState(newBoardState); // Update the board panel with the new state
    }



    public static void main(String[] args) {
        int[][] initialBoard = {
                { -1, -1, -1, -1, -1, -1, -1, -1 },
                { -1, -1, -1, -1, -1, -1, -1, -1 },
                { 0, 0, 0, 0, 0, 0, 0, 0 },
                { 0, 0, 0, 0, 0, 0, 0, 0 },
                { 0, 0, 0, 0, 0, 0, 0, 0 },
                { 0, 0, 0, 0, 0, 0, 0, 0 },
                { 1, 1, 1, 1, 1, 1, 1, 1 },
                { 1, 1, 1, 1, 1, 1, 1, 1 }
        };

        RunGame game = new RunGame(initialBoard);

        int currentPlayer = 1; // Start with player 1

        while (true) {
            int[][] currentBoard = game.getBoardState();

            // Check if the game terminates
            int terminationStatus = game.gameTerminate();
            if (terminationStatus == 1) {
                System.out.println("Player 1 wins!");
                break;
            } else if (terminationStatus == 2) {
                System.out.println("Player 2 wins!");
                break;
            }

            // Choose a random move for the current player
            int[][] newBoard = game.chooseRandomMove(currentPlayer);

            // Update the board with the new state
            game.setBoardState(newBoard);

            // Switch to the next player
            currentPlayer = currentPlayer == 1 ? -1 : 1;
        }
    }
}

