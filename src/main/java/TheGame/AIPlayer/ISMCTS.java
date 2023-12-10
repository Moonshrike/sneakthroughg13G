package TheGame.AIPlayer;

import java.util.ArrayList;

/**
    How algorithm is supposed to flow:
    Input: current state before the move
        select the node to check according to UCB
        expand the tree with the node (generate the possible information in it X times)
        play-out (random "battle of apes" X times)
        back-propagate (update node information according to the traversal)
    Output: the next best move
 */

public class ISMCTS {
    static final double UCB_CONSTANT = 0.4;
    private int simulationCount = 0;
    private int nodeCount = 0;
    private int maxDepth;
    private int bf;
    private int time_limit;

    public static void main(String[] args) {
        ISMCTS ismcts = new ISMCTS(5);

//        ismcts.run(int[][]);
    }

    public int getNodeCount() {
        return nodeCount;
    }
    public void incrementNodeCount(){
        this.nodeCount++;
    }

    class Node{

        Node parent;
        ArrayList<Node> children;
        private int[][] state;
        private float winrate;
        private int visits = 0;
        private boolean isWinningNode;

        public Node(Node parent, int[][] state){
            this.parent = parent;
            this.state = state;
            this.isWinningNode = false;
        }

        public void setChildren(ArrayList<Node> children) {
            this.children = children;
        }

        public void isWinningNode() {
            this.isWinningNode = true;
        }

        public void updateVisits() {
            this.visits += 1;
        }

        public void setWinrate(float winrate) {
            this.winrate = winrate;
        }

        public int getVisits() {
            return visits;
        }

        public float getWinrate() {
            return winrate;
        }
    }
    public ISMCTS(int maxDepth){
        this.maxDepth = maxDepth;
    }

    public void run(int[][] currentState){
        selection(new Node(null, currentState));
    }


    public int[][] selection(Node root){
        int[][] successfullState = new int[8][8];

        return successfullState;
    }

    public void expansion(){

    }

    public void simulation(){

    }

    public void backpropagation(){

    }

}
