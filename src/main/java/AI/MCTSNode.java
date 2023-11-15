package AI;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class MCTSNode {
    int[][] boardState;
    MCTSNode parent;
    List<MCTSNode> children;
    int wins;
    int visits;
    boolean playerOne;

    // Constructor
    public MCTSNode(int[][] boardState, boolean playerOne) {
        this.boardState = boardState;
        this.playerOne = playerOne;
        this.children = new ArrayList<>();
        this.wins = 0;
        this.visits = 1;
    }

    // Check if the node is a leaf node (no children)
    public boolean isLeaf() {
        return children.isEmpty();
    }

    // Select a child node using UCT (Upper Confidence Bound applied to Trees)
    public MCTSNode selectChild() {
        MCTSNode selected = null;
        System.out.println("Selecting child. Children count: " + children.size());
        double bestValue = -Double.MAX_VALUE;
    
        for (MCTSNode child : children) {
            double uctValue = child.wins / (double) child.visits +
                             Math.sqrt(2) * Math.sqrt(Math.log(visits) / (double) child.visits);
            System.out.println("UCT value: " + uctValue);
    
            if (uctValue > bestValue) {
                System.out.println("Switching to a new child node");
                selected = child;
                bestValue = uctValue;
            }
        }
    
        if (selected == null) {
            System.out.println("No child selected. Possible empty child list.");
        }
    
        return selected;
    }
    

    // Add a child node to this node
    public void addChild(int[][] newBoardState) {
        MCTSNode childNode = new MCTSNode(newBoardState, !this.playerOne); // Toggle turn for child
        childNode.parent = this;
        this.children.add(childNode);
    }

    // Update this node's statistics after a simulation
    public void updateStats(boolean win) {
        visits++;
        if (win) {
            wins++;
        }
    }

    // Perform a random simulation starting from this node
    public boolean simulate() {
        // Here you need to implement the simulation logic for your specific game.
        // This usually involves playing out the game randomly from this state to a terminal state.
        // Return true if the simulation results in a win for the current player, else false.
        Random random = new Random();
        return random.nextBoolean(); // Placeholder simulation logic
    }

    // Backpropagate the result from a simulation
    public void backPropagate(boolean win) {
        MCTSNode node = this;
        while (node != null) {
            node.visits++;
            if (win) {
                node.wins += 1; // Incrementing wins based on actual outcomes
            }
            node = node.parent;
        }
    }
}
