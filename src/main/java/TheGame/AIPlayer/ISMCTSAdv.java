package TheGame.AIPlayer;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ISMCTSAdv {
    public int theMove;
    private final int iterations;
    private int simulationCount = 0;
    private int capturedPawns;
    public int depth = 0;
    public int maxDepth;

    public static void main(String[] args) {
        ISMCTSAdv ismcts = new ISMCTSAdv(10000, 1, 1);
        int[][] board = {
                { 0, 0, 0, 0, 0, 0, 0, 0 },
                { 0, 0, 0, 0, 0, 0, 0, 0 },
                { 0, 0, 0, 0, 0, 0, 0, 0 },
                { 0, 0, 0, 0, 0, 0, 0, 0 },
                { 0, 0, 0, 0, 0, 0, 0, 0 },
                { 0, 0, 0, 0, 0, 0, 0, 0 },
                { 1, 1, 1, 1, 1, 1, 1, 1 },
                { 1, 1, 1, 1, 1, 1, 1, 1 }
        };
        ismcts.run(board, 1, 0);
        ismcts.run(board, 1, 0);
    }

    public ISMCTSAdv(int iterations, int depth, double UCT){
        this.iterations = iterations;
        this.maxDepth = depth;
        ISMCTSAdv.Node.UCT_CONSTANT = UCT;
    }

    public int move;
    public int successfulOutcome;

    public int[][] run(int[][] currentState, int move, int capturedPawns){
        int iter = 0;
        this.move = move;
        this.theMove = this.move;
        this.successfulOutcome = this.move%2;
        ISMCTSAdv.Node theRoot = new ISMCTSAdv.Node(null, currentState);
        ArrayList<int[][]> legalMoves = theRoot.generateLegalMoves();
        if(this.successfulOutcome == 1){theRoot.setState(determinizeB(theRoot.getState(), move, capturedPawns));}
        if(this.successfulOutcome == 0){theRoot.setState(determinizeW(theRoot.getState(), move, capturedPawns));}

        while(iter <= iterations && depth <= maxDepth){
            theMove = this.move;
            iter++;
//            System.out.println(theRoot.winrate);
//            System.out.println(iter++);
//            System.out.println(depth);
            ISMCTSAdv.Node selected = selection(theRoot);
//            System.out.println(theMove);
//            System.out.println(selected);
//            for (int i = 0; i < selected.getState().length; i++) {
//                for (int j = 0; j < selected.getState().length; j++) {
//                    System.out.print(selected.getState()[i][j]);
//                }
//                System.out.println(" ");
//            }
            ISMCTSAdv.Node expanded = expansion(selected);
            int outcome = simulation(expanded, successfulOutcome);
            backpropagation(expanded, outcome);
            depth = theMove - this.move;
//            System.out.println(depth);
        }
        int highestIndex = 0;
        double highestWinrate = 0;
        for (int i = 0; i < theRoot.children.size(); i++) {
            System.out.print(theRoot.children.get(i).winrate + " ");
            if(theRoot.children.get(i).winrate > highestWinrate){
                highestWinrate = theRoot.children.get(i).winrate;
                highestIndex = i;
            }
        }
        System.out.println(theRoot.children.get(highestIndex).winrate);
        return legalMoves.get(highestIndex);
    }


    public ISMCTSAdv.Node selection(ISMCTSAdv.Node root){
        if (root.hasChildren()) {
            theMove++;
            int successorIter = 0;
            double maxUCT = 0;
            for (int i = 0; i < root.children.size(); i++) {
                if(maxUCT == Double.POSITIVE_INFINITY){
                    break;
                }
                if (root.children.get(i).isTerminalB()){
                    backpropagation(root.children.get(i), 1-this.successfulOutcome);
                }
                if (root.children.get(i).isTerminalW()){
                    backpropagation(root.children.get(i), this.successfulOutcome);
                }
                if (root.children.get(i).UCT() > maxUCT && !root.children.get(i).isTerminalW() && !root.children.get(i).isTerminalB()){
                    maxUCT = root.children.get(i).UCT();
                    successorIter = i;
                }
            }
//            System.out.println(maxUCT + " " + root.winrate);
            if (maxUCT <= root.winrate){
                return root;
            } else{
                return selection(root.children.get(successorIter));
            }
        } else {
            return root;
        }
    }


    public ISMCTSAdv.Node expansion(ISMCTSAdv.Node root) {
//        if (root.hasUntriedMoves()) {
//            int[][] nextMove = root.getNextUntriedMove();
//
//            Node newChild = new Node(root, nextMove);
//            root.addChild(newChild);
//            return newChild;
//        } else {
//            return null;
//        }

//
        root.generateLegalMoves();
        for (int[][] move : root.legalMoves) {
            ISMCTSAdv.Node newChild = new ISMCTSAdv.Node(root, move);
            root.addChild(newChild);
        }
        return root.children.get(0);

    }

    public int[][] determinizeW(int[][] playersState, int moveCount, int captured) {
        Random random = new Random();

        int[][] initState = LegalBoardGenerator.createCopy(playersState);

        for (int i = 0; i < initState.length; i++) {
            for (int j = 0; j < initState[0].length; j++) {
                if((i == 7 || i == 6) && (initState[i][j] != -1) ){
                    initState[i][j] = 1;
                }
            }
        }
        for (int i = 0; i < moveCount; i++) {
            if(!(new ISMCTSAdv.Node(null, initState).isTerminalW())) {
//                for (int j = 0; j < initState.length; j++) {
//                    for (int z = 0; z < initState.length; z++) {
//                        System.out.print(initState[j][z]);
//                    }
//                    System.out.println(" ");
//                }
                List<int[][]> possibleMoves = LegalBoardGenerator.generatorForWhite(initState);
                int randomIndex = random.nextInt(possibleMoves.size());
                initState = possibleMoves.get(randomIndex);
            }
        }
        return initState;
    }
    public int[][] determinizeB(int[][] playersState, int moveCount, int captured){
        Random random = new Random();

        int[][] initState = LegalBoardGenerator.createCopy(playersState);

        for (int i = 0; i < initState.length; i++) {
            for (int j = 0; j < initState[0].length; j++) {
                if((i == 0 || i == 1) && (initState[i][j] != 1) ){
                    initState[i][j] = -1;
                }
            }
        }
        for (int i = 0; i < moveCount; i++) {
            if(!(new ISMCTSAdv.Node(null, initState).isTerminalB())) {
//                for (int j = 0; j < initState.length; j++) {
//                    for (int z = 0; z < initState.length; z++) {
//                        System.out.print(initState[j][z]);
//                    }
//                    System.out.println(" ");
//                }
                List<int[][]> possibleMoves = LegalBoardGenerator.generatorForBlack(initState);
                int randomIndex = random.nextInt(possibleMoves.size());
                initState = possibleMoves.get(randomIndex);
            }
        }
        return initState;
    }

    public int simulation(ISMCTSAdv.Node node, int player){
        node.updateVisits();
        int win = 0;
        //random play simulation
        if (AITest.simulateGame(node.state, player) == this.successfulOutcome){win = 1;}
        return win;
    }

    public void backpropagation(ISMCTSAdv.Node expanded, int outcome){

        if(expanded.parent == null){
            expanded.updateVisits();
            expanded.updateWinrate(outcome);
        }else{
            expanded.updateVisits();
            expanded.updateWinrate(outcome);
            backpropagation(expanded.parent, outcome);
        }

    }

    class Node{
        static double UCT_CONSTANT = 0.4;

        ISMCTSAdv.Node parent;
        ArrayList<ISMCTSAdv.Node> children = new ArrayList<>();
        ArrayList<int[][]> legalMoves;
        private int[][] state;
        private float winrate;
        private float wins;
        private int visits = 0;
        private boolean isWinningNode;

        public Node(ISMCTSAdv.Node parent, int[][] state){
            this.parent = parent;
            this.state = state;
            this.isWinningNode = false;
        }
        public ArrayList<int[][]> generateLegalMoves(){
//            System.out.println(this.isTerminalW()+" "+this.isTerminalB());

            if (!this.isTerminalW() && ((theMove)%2 == 1)) this.legalMoves = LegalBoardGenerator.generatorForWhite(state);
            if (!this.isTerminalB() && ((theMove)%2 == 0)) this.legalMoves = LegalBoardGenerator.generatorForBlack(state);
            return this.legalMoves;
        }

        public boolean isTerminalW() {

            // Check if any white pawn reached row 0
            for (int col = 0; col < this.state.length; col++) {
                if (this.state[0][col] == 1) {
//                    System.out.println("Is terminal");
//                    this.updateWinrate(1);
                    return true;

                }
            }
            return false;
        }
        public boolean isTerminalB(){

            for (int col = 0; col < this.state.length; col++) {
                if (this.state[7][col] == -1) {
//                    System.out.println("Is terminal");
//                    this.updateWinrate(1);
                    return true;

                }
            }

            return false;
        }

        public boolean hasUntriedMoves() {
            return !legalMoves.isEmpty();
        }

        public int[][] getNextUntriedMove() {
            if (hasUntriedMoves()) {
                return legalMoves.remove(0); // Remove and return the first untried move
            }
            return null; // or throw an exception indicating that there are no untried moves
        }


        public int[][] getState() {
            return state;
        }

        public double UCT(){
            if (this.visits == 0){
                return Double.POSITIVE_INFINITY;
            }
            return winrate + UCT_CONSTANT * Math.sqrt(Math.log(parent.visits)/this.visits);
        }
        public boolean hasChildren(){
            return !children.isEmpty();
        }

        public void addChild(ISMCTSAdv.Node child) {
            children.add(child);
        }

        public void isWinningNode() {
            this.isWinningNode = true;
        }

        public void updateVisits() {
            this.visits += 1;
        }
        public void updateWinrate(int outcome){
            wins += outcome;
            this.winrate = (wins/visits);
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

        public void setState(int[][] state) {
            this.state = state;
        }
    }

}
