package TheGame.AIPlayer;

import TheGame.GUI.GUI;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class RunGameOLD {



        private int[][] board;
    
        public RunGameOLD() {
            // Initialize the board in the constructor or another initialization method
            this.board = initializeBoard();
        }
    
        public static void main(String[] args) {
            RunGameOLD aiTest = new RunGameOLD(); // Create an instance of AITest to access the board
            Board gameBoard = new Board(aiTest.board); // Pass the board to the Board class
            simulateGame(gameBoard);
        }


    public static void simulateGame(Board gameBoard) {
        //int[][] board = initializeBoard();
        int[][] board = gameBoard.getBoardState();
    
        Boolean playerOne = true;
        //Board gameBoard = new Board(board); // Create an instance of the Board class
    
        while (!GameTerminate(board)) {
            wait(500);
            int[][] newBoardState;
            if (playerOne) {
                List<int[][]> possibleMoves = getPossibleMovesColor(board, true);
                newBoardState = chooseRandomMove(possibleMoves);
                board = newBoardState;
                gameBoard.setBoardState(board); // Update the board state
            } else {
                // AI's turn
                List<int[][]> possibleMoves = getPossibleMovesColor(board, false);
                newBoardState = chooseRandomMove(possibleMoves);
                board = newBoardState;
                gameBoard.setBoardState(board); // Update the board state
            }
    
            // Switch turn
            playerOne = !playerOne;
        }
    }
    

    public static int[][] initializeBoard() {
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

    // public static Boolean GameTerminate(int[][] board) {
    //     int numRows = board.length;
    //     int numCols = board[0].length;

    //     // Check if any white pawn reached row 0
    //     for (int col = 0; col < numCols; col++) {
    //         if (board[0][col] == 1) {
    //             return true;

    //         }
    //     }

    //     // Check if any black pawn reached row 7
    //     for (int col = 0; col < numCols; col++) {
    //         if (board[numRows - 1][col] == -1) {

    //             return true;
    //         }
    //     }

    //     return false;
    // }


    public static Boolean GameTerminate(int[][] board) {
        if (board == null || board.length == 0 || board[0].length == 0) {
            return false; // Handle empty or uninitialized board
        }
    
        int numRows = board.length;
        int numCols = board[0].length;
    
        // Check if any white pawn reached row 0
        for (int col = 0; col < numCols; col++) {
            if (board[0][col] == 1) {
                return true;
            }
        }
    
        // Check if any black pawn reached row numRows - 1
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
                    for (int dy : new int[] { -1, 1 }) {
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

    // public static int[][] chooseRandomMove(List<int[][]> possibleMoves) {
    // if (possibleMoves == null || possibleMoves.isEmpty()) {
    // return null; // or handle this case as you see fit
    // }

    // Random random = new Random();
    // int randomIndex = random.nextInt(possibleMoves.size());
    // return possibleMoves.get(randomIndex);
    // }

    public static int[][] chooseRandomMove(List<int[][]> possibleMoves) {
        if (possibleMoves == null || possibleMoves.isEmpty()) {
            return null; // Handle this case as needed
        }

        MonteCarloTreeSearch mcts = new MonteCarloTreeSearch();
        MonteCarloTreeSearch.Node rootNode = mcts.new Node(null, false); // Create a root node for the MCTS

        // Run MCTS to find the best move (the winning node)
        MonteCarloTreeSearch.Node winningNode = mcts.monteCarloTreeSearch(rootNode);

        // Retrieve the index of the best move among the child nodes of the winning node
        int bestMoveIndex = rootNode.childNodes.indexOf(winningNode);
// <<<<<<< HEAD
//
//         System.out.println(bestMoveIndex);
//
//         return possibleMoves.get(bestMoveIndex);
//     }
//
// =======
// >>>>>>> 9f6e24e5ab2567f9d8af4ed15f080c3095ee4253


        if (bestMoveIndex >= 0 && bestMoveIndex < possibleMoves.size()) {
            return possibleMoves.get(bestMoveIndex);
        } else {
            
            return null;
            
        }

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
