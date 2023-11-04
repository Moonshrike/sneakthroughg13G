package TheGame.AIPlayer;

import java.util.ArrayList;
import java.util.Random;

import TheGame.GUI.PawnMovement;

class Node {
    int visits;
    double value;
    Node parent;
    ArrayList<Node> children;

    public Node(Node parent) {
        this.parent = parent;
        this.visits = 0;
        this.value = 0;
        this.children = new ArrayList<>();
    }

    // Add other fields relevant to your problem domain
}


public class MCTS {


    private static Node select(Node node) {
        if (isLeaf(node)) {
            if (node.value == 0) {
                return rollout(node);
            } else {
                Node expandedNode = expand(node);
                return rollout(expandedNode);
            }
        } else {
            return selectBestUCB1Child(node);
        }
    }


    private static boolean isLeaf(Node node) {
        return node.children.isEmpty();
    }


    private static Node expand(Node node) {
        // Implement logic to create a new child node, e.g., based on available actions and next state
        Node childNode = new Node(node);
        node.children.add(childNode);
        return childNode;
    }


    private static Node selectBestUCB1Child(Node node) {

        if (node.children.isEmpty()) {
            return node; // No children, return the current node
        }


        double maxUCB1 = Double.NEGATIVE_INFINITY;
        Node bestChild = null;

        for (Node child : node.children) {
            double ucb1Value = ucb1(node, child);
            if (ucb1Value > maxUCB1) {
                maxUCB1 = ucb1Value;
                bestChild = child;
            }
        }

        return bestChild;
    }


    private static double ucb1(Node parent, Node child) {

        double C = Math.sqrt(2.0);

        double exploitationTerm = child.value / (child.visits + 1);
        double explorationTerm = C * Math.sqrt(Math.log(parent.visits + 1) / (child.visits + 1));
        return exploitationTerm + explorationTerm;
    }


    private static Node rollout(Node node) {
        while (true) {
            if (isTerminal(node)) {
                return node;
            } else {
                // Choose a random action Ai from the available actions at state Si
                Node simulatedNode = simulateRandomAction(node, "white");
                node = simulatedNode;
            }
        }
    }


    private static Node simulateRandomAction(Node node, String player) {
        PawnMovement pawnMovement = new PawnMovement();
    
        int[][] board = node.getBoard(); // Assuming you have a method to get the board from the node
        int[][] newBoard = new int[8][8]; // Create a new board for the simulated state
    
        Random random = new Random();
        int startX, startY, endX, endY;
    
        do {
            // Generate random coordinates for the move
            startX = random.nextInt(8);
            startY = random.nextInt(8);
            endX = random.nextInt(8);
            endY = random.nextInt(8);
    
            // Check if the move is valid based on the player's color
            if (player.equals("white")) {
                if (pawnMovement.isValidMoveWhite(board, startX, startY, endX, endY)) {
                    break; // Valid move found
                }
            } else if (player.equals("black")) {
                if (pawnMovement.isValidMoveBlack(board, startX, startY, endX, endY)) {
                    break; // Valid move found
                }
            }
        } while (true);
    
        // Create a new board state after making the random move
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                newBoard[i][j] = board[i][j];
            }
        }
    
        newBoard[endY][endX] = newBoard[startY][startX];
        newBoard[startY][startX] = 0; // Assuming 0 represents an empty cell
    
        Node simulatedNode = new Node(node);
        simulatedNode.setBoard(newBoard); // Update the board in the new node
    
        return simulatedNode; // Return the simulated node with the updated board state
    }
    

        private static boolean isTerminal(Node node) {

        PawnMovement pawnMovement = new PawnMovement();

        int[][] board = node.getBoard(); // Assuming you have a method to get the board from the node
        int result = pawnMovement.GameTerminate(board);

        // Check if the result indicates a terminal state
        if (result == 1 || result == 2) {
        return true; // Game is in a terminal state
        }

        return false; // Game is not in a terminal state
    }


    private static void backpropagate(Node node, double result) {
        while (node != null) {
            node.visits++;
            node.value += result;
            node = node.parent;
        }
    }



    public static void main(String[] args) {
        State initialState = new State(); // Create the initial game state with the game board
        Node root = new Node(null); // Create the root node
        int iterations = 1000; // Number of MCTS iterations

        for (int i = 0; i < iterations; i++) {
            Node selectedNode = select(root);
            double result = simulate(selectedNode);
            backpropagate(selectedNode, result);
        }

        // After running MCTS for a certain number of iterations, you can choose the best move
        Node bestChild = selectBestUCB1Child(root);

        // Update the game board in the initial state with the board from the bestChild
        initialState.setBoard(bestChild.getBoard());

        // Now you have the updated game board in the 'initialState' object
        int[][] updatedBoard = initialState.getBoard();
    }
}



