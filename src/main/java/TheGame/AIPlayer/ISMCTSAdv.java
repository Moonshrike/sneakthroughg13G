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
        ISMCTSAdv ismcts = new ISMCTSAdv(1000, 10, 1);
        int[][] board = {
                { 0, 0, 0, 0, 0, 0, 0, 0 },
                { 1, 0, 0, 0, 0, 0, 0, 0 },
                { 0, 0, 0, 0, 0, 0, 1, 0 },
                { 0, 0, 1, 0, 0, 0, 0, 0 },
                { 0, 0, 0, 0, 0, 0, 0, 0 },
                { 0, 0, 0, 0, 1, 0, 0, 0 },
                { 0, 0, 0, 0, 0, 0, 0, 0 },
                { 0, 0, 0, 0, 0, 0, 1, 0 }
        };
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
//        ArrayList<int[][]> legalMoves = theRoot.generateLegalMoves();
        int[][] determinizedCurrentState = new int[8][8];
        if(this.successfulOutcome == 1){
            determinizedCurrentState = determinizeB(currentState, move/2, capturedPawns);
            theRoot.setState(determinizedCurrentState);
        }
        if(this.successfulOutcome == 0){
            determinizedCurrentState = determinizeW(currentState, move/2, capturedPawns);
            theRoot.setState(determinizedCurrentState);        
        }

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
//                System.out.println("Yeah it is for B");

                backpropagation(selected, 1-this.successfulOutcome);
            }else if(selected.isTerminalW()){
//                System.out.println("Yeah it is for W");

                backpropagation(selected, this.successfulOutcome);
            }else{
                ISMCTSAdv.Node expanded = expansion(selected);
                int outcome = simulation(expanded, this.successfulOutcome);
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
        System.out.println("The current state of position");
        System.out.println(Arrays.deepToString(currentState));
        System.out.println("Determinized current state");
        System.out.println(Arrays.deepToString(determinizedCurrentState));
        System.out.println("Determinized winning move (player's pos must be the same for the Chosen move)");
        System.out.println(Arrays.deepToString(theRoot.children.get(highestIndex).getState()));
//
        System.out.println("The winrate of the node: "+theRoot.children.get(highestIndex).winrate);
        int [][] toOutput = theRoot.children.get(highestIndex).getState();

        for (int i = 0; i < determinizedCurrentState.length; i++) {
            for (int j = 0; j < determinizedCurrentState.length; j++) {
                if(determinizedCurrentState[i][j] != toOutput[i][j]){
//                    System.out.print(i + " " + j);
//                    System.out.println(" " + toOutput[i][j]);
                    currentState[i][j] = toOutput[i][j];
                }
            }
        }
        System.out.println("To output");
        System.out.println(Arrays.deepToString(currentState));
        return currentState;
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
            if(theMove%2 == 1){
                for (int i = 0; i < root.children.size(); i++) {
                    if(maxUCT == Double.POSITIVE_INFINITY){
                        break;
                    }

                    if (root.children.get(i).UCT() > maxUCT){
                        maxUCT = root.children.get(i).UCT();
                        successorIter = i;
                    }
                }
                if (maxUCT <= root.winrate){
                    return root;
                } else {
                    return selection(root.children.get(successorIter));
                }
            } else{
                for (int i = 0; i < root.children.size(); i++) {
                    if(maxUCT == Double.POSITIVE_INFINITY){
                        break;
                    }
                    if (-root.children.get(i).UCT() < maxUCT){
                        maxUCT = root.children.get(i).UCT();
                        successorIter = i;
                    }
                }
                if (maxUCT >= root.winrate){
                    return root;
                } else {
                    return selection(root.children.get(successorIter));
                }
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

        int[][] determinized = LegalBoardGenerator.createCopy(playersState);

        int revealedMoveCountApprox = 0;
        ArrayList<int[]> revealedPositions = new ArrayList<>();


        for (int i = 0; i < determinized.length; i++) {
            for (int j = 0; j < determinized[0].length; j++) {
                if(determinized[i][j] == 1){
                    revealedMoveCountApprox+=i-1;
                    determinized[i][j] = 0;
                    revealedPositions.add(new int[]{i, j});
                }
                if((i == 7 || i == 6) && (determinized[i][j] != -1) ){
                    determinized[i][j] = 1;
                }
            }
        }
//        System.out.println("revealed: " + revealedPositions.size());
        for (int i = 0; i < moveCount-revealedMoveCountApprox; i++) {
           
                List<int[][]> possibleMoves = LegalBoardGenerator.generatorForWhite(determinized);
                for (int[][] move : possibleMoves) {
                    if(!(new ISMCTSAdv.Node(null, move).isTerminalW())){
                        int randomIndex = random.nextInt(possibleMoves.size());
                        determinized = possibleMoves.get(randomIndex);
                    }
                }
                
        }
        for (int i = 0; i < revealedPositions.size(); i++) {
            determinized[revealedPositions.get(i)[0]][revealedPositions.get(i)[1]] = 1;
        }
        for (int i = 0; i < determinized.length; i++) {
            for (int j = 0; j < determinized.length; j++) {
                if(playersState[i][j] == -1){
                    determinized[i][j] = -1;
                }
                if(playersState[i][j] == 1){
                    determinized[i][j] = 1;
                }
            }
        }

//        for (int i = 0; i < determinized.length; i++) {
//            for (int j = 0; j < determinized.length; j++) {
//                if(playersState[i][j] != determinized[i][j]){
//                    de_determinizationList.add(new int[][]{{i, j},{playersState[i][j]}});
//                }
//            }
//        }
        for (int j = 0; j < 8; j++) {
            if (determinized[0][j] == 1) {
                determinized[0][j] = 0;                   
            }
        }
        return determinized;
    }


    public int[][] determinizeB(int[][] playersState, int moveCount, int captured) {
        Random random = new Random();

        int[][] determinized = LegalBoardGenerator.createCopy(playersState);

        int revealedMoveCountApprox = 0;
        ArrayList<int[]> revealedPositions = new ArrayList<>();


        for (int i = 0; i < determinized.length; i++) {
            for (int j = 0; j < determinized[0].length; j++) {
                if(determinized[i][j] == -1){
                    revealedMoveCountApprox+=i+1;
                    determinized[i][j] = 0;
                    revealedPositions.add(new int[]{i, j});
                }
                if((i == 0 || i == 1) && (determinized[i][j] != 1) ){
                    determinized[i][j] = -1;
                }
            }
        }
//        System.out.println("revealed: " + revealedPositions.size());
        for (int i = 0; i < moveCount-revealedMoveCountApprox; i++) {
            List<int[][]> possibleMoves = LegalBoardGenerator.generatorForBlack(determinized);
                for (int[][] move : possibleMoves) {
                    if(!(new ISMCTSAdv.Node(null, move).isTerminalB())){
                        int randomIndex = random.nextInt(possibleMoves.size());
                        determinized = possibleMoves.get(randomIndex);
                    }
                }
        }
        for (int i = 0; i < revealedPositions.size(); i++) {
            determinized[revealedPositions.get(i)[0]][revealedPositions.get(i)[1]] = -1;
        }
        for (int i = 0; i < determinized.length; i++) {
            for (int j = 0; j < determinized.length; j++) {
                if(playersState[i][j] == 1){
                    determinized[i][j] = 1;
                }
                if(playersState[i][j] == -1){
                    determinized[i][j] = -1;
                }
            }
        }
        for (int j = 0; j < 8; j++) {
            if (determinized[7][j] == -1) {
                determinized[7][j] = 0;                   
            }
        }
        return determinized;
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

                    return true;

                }
            }
            return false;
        }
        public boolean isTerminalB(){

            for (int col = 0; col < this.state.length; col++) {
                if (this.state[7][col] == -1) {

                    return true;

                }
            }

            return false;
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
