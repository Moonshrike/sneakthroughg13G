package TheGame.AIPlayer;

import com.sun.scenario.animation.shared.ClipEnvelope;

import java.util.ArrayList;
import java.util.Arrays;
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
        if(this.successfulOutcome == 1){theRoot.setState(determinizeB(theRoot.getState(), move/2, capturedPawns));}
//        System.out.println((Arrays.deepToString(determinizeW(theRoot.getState(), move, capturedPawns))));
        if(this.successfulOutcome == 0){theRoot.setState(determinizeW(theRoot.getState(), move/2, capturedPawns));}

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
            if(selected.isTerminalB()){
                backpropagation(selected, 1-this.successfulOutcome);
            }else if(selected.isTerminalW()){
                backpropagation(selected, this.successfulOutcome);
            }else{
                ISMCTSAdv.Node expanded = expansion(selected);
                int outcome = simulation(expanded, successfulOutcome);
                backpropagation(expanded, outcome);
            }

            depth = theMove - this.move;
//            System.out.println(depth);
        }
        int highestIndex = 0;
        double highestWinrate = 0;
        for (int i = 0; i < theRoot.children.size(); i++) {
//            System.out.print(theRoot.children.get(i).winrate + " ");
            if(theRoot.children.get(i).winrate > highestWinrate){
                highestWinrate = theRoot.children.get(i).winrate;
                highestIndex = i;
            }
        }
        System.out.println("The current state of black position");
        System.out.println(Arrays.deepToString(currentState));
        System.out.println("Determinized winning move (black pos must be the same for the Chosen move)");
        System.out.println(Arrays.deepToString(theRoot.children.get(highestIndex).getState()));
        System.out.println("Chosen move");
        System.out.println(Arrays.deepToString(legalMoves.get(highestIndex)));
        
        System.out.println("The winrate of the node: "+theRoot.children.get(highestIndex).winrate);
//        System.out.println(legalMoves.size() + " " + theRoot.children.size());
        return legalMoves.get(highestIndex);
    }


    public ISMCTSAdv.Node selection(ISMCTSAdv.Node root){
        if (root.isTerminalB()){
//            System.out.println("Yeah, is bterminal");
            theMove--;
//            backpropagation(root, 1-this.successfulOutcome);
            return (root);
        }
        if (root.isTerminalW()){
//            System.out.println("Yeah, is wterminal");

            theMove--;
//            backpropagation(root, this.successfulOutcome);
            return (root);
        }
        if (root.hasChildren()) {
            theMove++;
            int successorIter = 0;
            double maxUCT = 0;
            for (int i = 0; i < root.children.size(); i++) {
                if(maxUCT == Double.POSITIVE_INFINITY){
                    break;
                }

                if (root.children.get(i).UCT() > maxUCT){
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
//
//        System.out.println(root.isTerminalW() + " " + root.isTerminalB());
//        if(root.legalMoves.isEmpty()){}
        if (root.isTerminalW() || root.isTerminalB()){return root;}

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

        int revealedMoveCountApprox = 0;
        ArrayList<int[]> revealedPositions = new ArrayList<>();


        for (int i = 0; i < initState.length; i++) {
            for (int j = 0; j < initState[0].length; j++) {
                if(initState[i][j] == 1){
                    revealedMoveCountApprox+=i-1;
                    initState[i][j] = 0;
                    revealedPositions.add(new int[]{i, j});
                }
                if((i == 7 || i == 6) && (initState[i][j] != -1) ){
                    initState[i][j] = 1;
                }
            }
        }
        System.out.println("revealed: " + revealedPositions.size());
        for (int i = 0; i < moveCount-revealedMoveCountApprox; i++) {
            if(!(new ISMCTSAdv.Node(null, initState).isTerminalW() || new ISMCTSAdv.Node(null, initState).isTerminalB())) {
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
        for (int i = 0; i < revealedPositions.size(); i++) {
            initState[revealedPositions.get(i)[0]][revealedPositions.get(i)[1]] = 1;
        }
        for (int i = 0; i < initState.length; i++) {
            for (int j = 0; j < initState.length; j++) {
                if(playersState[i][j] == -1){
                    initState[i][j] = -1;
                }
                if(playersState[i][j] == 1){
                    initState[i][j] = 1;
                }
                if(initState[i][j] == -1 && initState[i+1][j] == 1 && playersState[i+1][j] != 1){
                    initState[i + 1][j] = 0;
                }
            }
        }
        return initState;
    }
    public int[][] determinizeB(int[][] playersState, int moveCount, int captured) {
        Random random = new Random();

        int[][] initState = LegalBoardGenerator.createCopy(playersState);

        int revealedMoveCountApprox = 0;
        ArrayList<int[]> revealedPositions = new ArrayList<>();


        for (int i = 0; i < initState.length; i++) {
            for (int j = 0; j < initState[0].length; j++) {
                if(initState[i][j] == -1){
                    revealedMoveCountApprox+=i+1;
                    initState[i][j] = 0;
                    revealedPositions.add(new int[]{i, j});
                }
                if((i == 7 || i == 6) && (initState[i][j] != 1) ){
                    initState[i][j] = -1;
                }
            }
        }
        System.out.println("revealed: " + revealedPositions.size());
        for (int i = 0; i < moveCount-revealedMoveCountApprox; i++) {
            if(!(new ISMCTSAdv.Node(null, initState).isTerminalW() || new ISMCTSAdv.Node(null, initState).isTerminalB())) {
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
        for (int i = 0; i < revealedPositions.size(); i++) {
            initState[revealedPositions.get(i)[0]][revealedPositions.get(i)[1]] = -1;
        }
        for (int i = 0; i < initState.length; i++) {
            for (int j = 0; j < initState.length; j++) {
                if(playersState[i][j] == 1){
                    initState[i][j] = 1;
                }
                if(playersState[i][j] == 1){
                    initState[i][j] = -1;
                }
                if(initState[i][j] == 1 && initState[i-1][j] == -1 && playersState[i-1][j] != -1){ //legality preservation
                    initState[i - 1][j] = 0;
                }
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
