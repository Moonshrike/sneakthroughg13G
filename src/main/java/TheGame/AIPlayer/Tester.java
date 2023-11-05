package TheGame.AIPlayer;

public class Tester {
    public static void main(String[] args) {
        // Create a new Tic-Tac-Toe board
        Board board = new Board();

        // Set the player number (1 or 2, for example)
        int playerNo = Board.P1;

        // Create an instance of MonteCarloTreeSearch
        MonteCarloTreeSearch mcts = new MonteCarloTreeSearch();

        // Find the next move for the AI player
        Board nextMove = mcts.findNextMove(board, playerNo);

        // Print the resulting board
        printBoard(nextMove);
    }

    private static void printBoard(Board board) {
        int[][] boardValues = board.getBoardValues();
        for (int i = 0; i < Board.DEFAULT_BOARD_SIZE; i++) {
            for (int j = 0; j < Board.DEFAULT_BOARD_SIZE; j++) {
                int cellValue = boardValues[i][j];
                if (cellValue == Board.P1) {
                    System.out.print("X ");
                } else if (cellValue == Board.P2) {
                    System.out.print("O ");
                } else {
                    System.out.print("_ ");
                }
            }
            System.out.println();
        }
    }
}