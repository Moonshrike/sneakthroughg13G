package TheGame.AIPlayer;


public class Tester {

    public static void main(String[] args) {
        Board board = new Board();
        MonteCarloTreeSearch mcts = new MonteCarloTreeSearch();

        int currentPlayer = Board.P1;

        while (true) {
            System.out.println("Current board:");
            board.printBoard();

            if (board.checkStatus() == Board.IN_PROGRESS) {
                if (currentPlayer == Board.P1) {
                    System.out.println("Player 1's turn");
                    board = mcts.findNextMove(board, currentPlayer);

                } else {
                    System.out.println("AI's turn (Player 2)");
                    board = mcts.findNextMove(board, currentPlayer);
                }
                currentPlayer = 3 - currentPlayer; // Switch players

                System.out.println("Updated board:");
                board.printBoard();
            } else {
                board.printStatus();
                break;
            }
        }
    }
}




