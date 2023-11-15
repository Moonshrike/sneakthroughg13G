package TheGame.AIPlayer;

import TheGame.GUI.GUI;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;



public class AITest {

    public static void main(String[] args) {
        simulateGame();
    }

    public static void simulateGame() {
        int[][] board = initializeBoard();
        GUI ui = new GUI(30, 30, 30);
        Boolean playerOne = true;
        MonteCarloTreeSearch mcts = new MonteCarloTreeSearch();
    
        while (!GameTerminate(board)) {
            wait(500);
            int[][] newBoardState;
    
            if (playerOne) {
                // Player 1's turn
                // Use MCTS to find the next move for Player 1
                Board currentBoard = new Board(board);
                Board nextBoard = mcts.findNextMove(currentBoard,1); // Assuming Player 1 is represented by 1
                newBoardState = nextBoard.getBoardValues();
                board = newBoardState;
                ui.setState(board);
            } else {
                // AI's turn
                // Use MCTS to find the next move for AI (Player 2)
                Board currentBoard = new Board(board);
                Board nextBoard = mcts.findNextMove(currentBoard,2); // Assuming Player 2 is represented by 2
                newBoardState = nextBoard.getBoardValues();
                board = newBoardState;
                ui.setState(board);
            }
    
            // Switch turn
            playerOne = !playerOne;
        }
    }
    
    

    public static int[][] initializeBoard(){
        int[][] totalBoard = {
            { -1, -1, -1, -1, -1, -1, -1, -1 },
            { -1, -1, -1, -1, -1, -1, -1, -1 },
            { 0, 0, 0, 0, 0, 0, 0, 0 },
            { 0, 0, 0, 0, 0, 0, 0, 0 },
            { 0, 0, 0, 0, 0, 0, 0, 0 },
            { 0, 0, 0, 0, 0, 0, 0, 0 },
            { 1, 1, 1, 1, 1, 1, 1, 1 },
            { 1, 1, 1, 1, 1, 1, 1, 1 }
    };
        return totalBoard;
    }

    public static Boolean GameTerminate(int[][] board) {
        int numRows = board.length;
        int numCols = board[0].length;

        // Check if any white pawn reached row 0
        for (int col = 0; col < numCols; col++) {
            if (board[0][col] == 1) {
                return true;
                
            }
        }

        // Check if any black pawn reached row 7
        for (int col = 0; col < numCols; col++) {
            if (board[numRows - 1][col] == -1) {

                return true;
            }
        }

        return false;
    }
    
    public static List<int[][]> getPossibleMovesColor(int[][] board, Boolean playerone) {
        List<int[][]> possibleStates = new ArrayList<>();
        int forwardStep = playerone ? -1 : 1;
        int turn = playerone ? 1 : -1;
        int enemy = playerone ? -1 : 1;
    
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                if (board[i][j] == turn) {
                    // Check forward move
                    int newI = i + forwardStep;
                    if (newI >= 0 && newI < 8 && board[newI][j] == 0) {
                        possibleStates.add(createNewState(board, i, j, newI, j));
                    }
                    // Check diagonal captures
                    for (int dy : new int[]{-1, 1}) {
                        int newJ = j + dy;
                        if (newI >= 0 && newI < 8 && newJ >= 0 && newJ < 8 && board[newI][newJ] == enemy) {
                            possibleStates.add(createNewState(board, i, j, newI, newJ));
                        }
                    }
                }
            }
        }
        return possibleStates;
    }
    
    private static int[][] createNewState(int[][] board, int fromRow, int fromCol, int toRow, int toCol) {
        int[][] newBoard = new int[8][8];
        for (int i = 0; i < board.length; i++) {
            System.arraycopy(board[i], 0, newBoard[i], 0, board[i].length);
        }
    
        newBoard[toRow][toCol] = newBoard[fromRow][fromCol];
        newBoard[fromRow][fromCol] = 0;
    
        return newBoard;
    }

    public static int[][] chooseRandomMove(List<int[][]> possibleMoves) {
    if (possibleMoves == null || possibleMoves.isEmpty()) {
        return null; // or handle this case as you see fit
    }

    Random random = new Random();
    int randomIndex = random.nextInt(possibleMoves.size());
    return possibleMoves.get(randomIndex);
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
