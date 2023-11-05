package TheGame.AIPlayer;

public class Tester {

        public static void main(String[] args) {
            Board initialBoard = new Board(); // Create an initial game board
            MonteCarloTreeSearch mcts = new MonteCarloTreeSearch(); // Create an instance of the Monte Carlo Tree Search
    
            // Define the player numbers
            int player1 = Board.P1; // Player 1
            int player2 = Board.P2; // Player 2 (AI)
    
            int currentPlayer = player1; // Start with Player 1
    
            while (initialBoard.checkStatus() == Board.IN_PROGRESS) {
                if (currentPlayer == player1) {
                    // Player 1's turn (human player)
                    // Implement code to get the human player's move and update the board.
                    // For example, you can use a Scanner to get input from the user.
                    // After the human player's move, set currentPlayer to player2 (AI) for the next turn.
                } else if (currentPlayer == player2) {
                    // Player 2's turn (AI player)
                    System.out.println("AI's Turn:");
                    initialBoard = mcts.findNextMove(initialBoard, player2);
    
                    // Print the board after AI's move
                    System.out.println("Board after AI's move:");
                    initialBoard.printBoard();
    
                    // After the AI's move, set currentPlayer to player1 (human player) for the next turn.
                    currentPlayer = player1;
                }
            }
    
            // Print the final status of the game
            initialBoard.printStatus();
        }
    }