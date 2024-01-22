package TheGame.AIPlayer;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

import static TheGame.AIPlayer.AITest.GameTerminate;
import static TheGame.AIPlayer.AITest.initializeBoard;

public class GameSimulation {


    public static void main(String[] args) throws InterruptedException {
        //simulateGame();

        Board gameBoard = new Board(State.totalBoard);

        simulateGameISMCTSAdvVSISMCTSAdv(gameBoard, 1000, Integer.MAX_VALUE, 0.4);
    }


    public static int simulateGameISMCTSVSRANDOM(Board gameBoard, int iterations, int depth, double UCTConst) throws InterruptedException {
        //int[][] board = initializeBoard();
        int[][] board = gameBoard.getBoardState();

        ISMCTS ismcts = new ISMCTS(iterations, depth, UCTConst);


        boolean playerOne = true;

        int move = 0;

//        gameBoard.setPlayerTurn(true); // Set player one's turn before the game starts
//        gameBoard.setBoardState(board);

        //Board gameBoard = new Board(board); // Create an instance of the Board class

        while (!GameTerminate(board)) {
            AITest.wait(0);
            int[][] newBoardState;
            Random random = new Random();
            int[][] nextMove = new int[8][8];
            move++;
            if (playerOne) {
//                gameBoard.setPlayerTurn(true);
//                List<int[][]> possibleMoves = LegalBoardGenerator.generatorForWhite(State.p1Board);
//                System.out.println("for white: " + possibleMoves.size());
//
//                if (isLegalMoveForWhite(State.p1Board, nextMove, board)){
//                    int randomIndex = random.nextInt(possibleMoves.size());
//                    nextMove = possibleMoves.get(randomIndex);
//                } else {
//                    nextMove = State.p1Board;
//                }
//
//                isCapture(State.p1Board, nextMove, board);

                nextMove = ismcts.run(State.p1Board, move);
                if(!isLegalMoveForWhite(State.p1Board, nextMove, board)){
                    nextMove = State.p1Board;
//                    System.out.println("No for white");
                }

                isCapture(State.p1Board, nextMove, board);
                visibilityPreserver(1, State.p2Board, State.p1Board, nextMove);

                State.p1Board = nextMove;

                board = updateTotalBoard(board, State.p1Board, State.p2Board);
                // Update the board state
            } else {
//                gameBoard.setPlayerTurn(false);
                // AI's turn
                List<int[][]> possibleMoves = LegalBoardGenerator.generatorForBlack(State.p2Board);
//                System.out.println("for black: " + possibleMoves.size());

                int randomIndex = random.nextInt(possibleMoves.size());
                nextMove = possibleMoves.get(randomIndex);
                if (!isLegalMoveForBlack(State.p2Board, nextMove, board)){
//                    System.out.println("No for black");
                    nextMove = State.p2Board;
                }

                isCapture(State.p2Board, nextMove, board);

                visibilityPreserver(-1, State.p1Board, State.p2Board, nextMove);

                State.p2Board = nextMove;

                board = updateTotalBoard(board, State.p1Board, State.p2Board);
            }
//            for (int i = 0; i < nextMove.length; i++) {
//                for (int j = 0; j < nextMove.length; j++) {
//                    System.out.print(State.p1Board[i][j]);
//                }
//                System.out.println(" ");
//            }
            gameBoard.setBoardState(board);

            // Switch turn
            playerOne = !playerOne;
        }
        if(!playerOne){
            System.out.println("White wins");
            return 1;
        } else {
            System.out.println("Black wins");
            return 0;
        }
//        System.out.println("terminated");
    }



    public static int simulateGameISMCTSVSRANDOMWithoutGraphics(Board gameBoard, int iterations, int depth, double UCTConst) throws InterruptedException {
        int[][] board = initializeBoard();
//        int[][] board = LegalBoardGenerator.createCopy(State.totalBoard);

        ISMCTS ismcts = new ISMCTS(iterations, depth, UCTConst);
//        ISMCTSAdv ismcts = new ISMCTSAdv(iterations, depth, UCTConst);


        boolean playerOne = true;

        int move = 0;


        while (!GameTerminate(board)) {
            AITest.wait(0);
            int[][] newBoardState;
            Random random = new Random();
            int[][] nextMove = new int[8][8];
            move++;
            if (playerOne) {
                nextMove = ismcts.run(State.p1Board, move);
                if(!isLegalMoveForWhite(State.p1Board, nextMove, board)){
                    nextMove = State.p1Board;
//                    System.out.println("No for white");
                }

                isCapture(State.p1Board, nextMove, board);
                visibilityPreserver(1, State.p2Board, State.p1Board, nextMove);

                State.p1Board = nextMove;

                board = updateTotalBoard(board, State.p1Board, State.p2Board);
                // Update the board state
            } else {
//                gameBoard.setPlayerTurn(false);
                // AI's turn
                List<int[][]> possibleMoves = LegalBoardGenerator.generatorForBlack(State.p2Board);
//                System.out.println("for black: " + possibleMoves.size());

                int randomIndex = random.nextInt(possibleMoves.size());
                nextMove = possibleMoves.get(randomIndex);
                if (!isLegalMoveForBlack(State.p2Board, nextMove, board)){
//                    System.out.println("No for black");
                    nextMove = State.p2Board;
                }

                isCapture(State.p2Board, nextMove, board);

                visibilityPreserver(-1, State.p1Board, State.p2Board, nextMove);

                State.p2Board = nextMove;

                board = updateTotalBoard(board, State.p1Board, State.p2Board);
            }
            // Switch turn
            playerOne = !playerOne;
        }
//        for (int i = 0; i < 8; i++) {
//                for (int j = 0; j < 8; j++) {
//                    System.out.print(board[i][j]);
//                }
//                System.out.println(" ");
//            }
        State.refresh();
        if(!playerOne){
//            System.out.println("White wins");
            return 1;
        } else {
//            System.out.println("Black wins");
            return 0;
        }
//        System.out.println("terminated");
    }

    public static int simulateGameISMCTSAdvVSRANDOM(Board gameBoard, int iterations, int depth, double UCTConst) throws InterruptedException {
        //int[][] board = initializeBoard();
        int[][] board = gameBoard.getBoardState();

        ISMCTSAdv ismcts = new ISMCTSAdv(iterations, depth, UCTConst);

        int wcaptured = 0;
        int bcaptured = 0;

        boolean playerOne = true;

        int move = 0;

//        gameBoard.setPlayerTurn(true); // Set player one's turn before the game starts
//        gameBoard.setBoardState(board);

        //Board gameBoard = new Board(board); // Create an instance of the Board class

        while (!GameTerminate(board)) {
            AITest.wait(0);
            int[][] newBoardState;
            Random random = new Random();
            int[][] nextMove = new int[8][8];
            move++;
            if (playerOne) {
//                gameBoard.setPlayerTurn(true);
//                List<int[][]> possibleMoves = LegalBoardGenerator.generatorForWhite(State.p1Board);
//                System.out.println("for white: " + possibleMoves.size());
//
//                if (isLegalMoveForWhite(State.p1Board, nextMove, board)){
//                    int randomIndex = random.nextInt(possibleMoves.size());
//                    nextMove = possibleMoves.get(randomIndex);
//                } else {
//                    nextMove = State.p1Board;
//                }
//
//                isCapture(State.p1Board, nextMove, board);

                nextMove = ismcts.run(State.p1Board, move, wcaptured);
                if(!isLegalMoveForWhite(State.p1Board, nextMove, board)){
                    nextMove = State.p1Board;
//                    System.out.println("No for white");
                }
                for (int i = 0; i < nextMove.length; i++) {
                    System.out.println(Arrays.toString(State.p1Board[i]) + "   " + Arrays.toString(nextMove[i]));

                }
                System.out.println("----");

                if (isCapture(State.p1Board, nextMove, board)){wcaptured++;};
                visibilityPreserver(1, State.p2Board, State.p1Board, nextMove);

                State.p1Board = nextMove;

                board = updateTotalBoard(board, State.p1Board, State.p2Board);
                // Update the board state
            } else {
//                gameBoard.setPlayerTurn(false);
                // AI's turn
                List<int[][]> possibleMoves = LegalBoardGenerator.generatorForBlack(State.p2Board);
//                System.out.println("for black: " + possibleMoves.size());

                int randomIndex = random.nextInt(possibleMoves.size());
                nextMove = possibleMoves.get(randomIndex);
                if (!isLegalMoveForBlack(State.p2Board, nextMove, board)){
//                    System.out.println("No for black");
                    nextMove = State.p2Board;
                }

                isCapture(State.p2Board, nextMove, board);

                visibilityPreserver(-1, State.p1Board, State.p2Board, nextMove);

                State.p2Board = nextMove;

                board = updateTotalBoard(board, State.p1Board, State.p2Board);
            }
//            for (int i = 0; i < nextMove.length; i++) {
//                for (int j = 0; j < nextMove.length; j++) {
//                    System.out.print(State.p1Board[i][j]);
//                }
//                System.out.println(" ");
//            }
            gameBoard.setBoardState(board);

            // Switch turn
            playerOne = !playerOne;
        }
        if(!playerOne){
            System.out.println("White wins");
            return 1;
        } else {
            System.out.println("Black wins");
            return 0;
        }
//        System.out.println("terminated");
    }

    public static int simulateGameISMCTSVSISMCTSAdv(Board gameBoard, int iterations, int depth, double UCTConst) throws InterruptedException {
        //int[][] board = initializeBoard();
        int[][] board = gameBoard.getBoardState();

        ISMCTS ismcts = new ISMCTS(iterations, depth, UCTConst);

        ISMCTSAdv ismctsadv = new ISMCTSAdv(iterations, depth, UCTConst);

        int wcaptured = 0;
        int bcaptured = 0;

        boolean playerOne = true;

        int move = 0;

//        gameBoard.setPlayerTurn(true); // Set player one's turn before the game starts
//        gameBoard.setBoardState(board);

        //Board gameBoard = new Board(board); // Create an instance of the Board class

        while (!GameTerminate(board)) {
            AITest.wait(10);
            int[][] nextMove = new int[8][8];
            move++;
            if (playerOne) {
//                gameBoard.setPlayerTurn(true);
//                List<int[][]> possibleMoves = LegalBoardGenerator.generatorForWhite(State.p1Board);
//                System.out.println("for white: " + possibleMoves.size());
//
//                if (isLegalMoveForWhite(State.p1Board, nextMove, board)){
//                    int randomIndex = random.nextInt(possibleMoves.size());
//                    nextMove = possibleMoves.get(randomIndex);
//                } else {
//                    nextMove = State.p1Board;
//                }
//
//                isCapture(State.p1Board, nextMove, board);

                nextMove = ismcts.run(State.p1Board, move);
                if(!isLegalMoveForWhite(State.p1Board, nextMove, board)){
                    nextMove = State.p1Board;
//                    System.out.println("No for white");
                }
//                for (int i = 0; i < nextMove.length; i++) {
//                    System.out.println(Arrays.toString(State.p1Board[i]) + "   " + Arrays.toString(nextMove[i]));
//
//                }
//                System.out.println("----");

                if (isCapture(State.p1Board, nextMove, board)){wcaptured++;};
                visibilityPreserver(1, State.p2Board, State.p1Board, nextMove);

                State.p1Board = nextMove;

                board = updateTotalBoard(board, State.p1Board, State.p2Board);
                // Update the board state
            } else {
//                gameBoard.setPlayerTurn(false);
                // AI's turn
                int[][] currState = LegalBoardGenerator.createCopy(State.p2Board);
                nextMove = ismctsadv.run(currState, move, bcaptured);
                System.out.println("This is the move that has been chosen by mctsadv: ");
                System.out.println(Arrays.deepToString(nextMove));
                if (!isLegalMoveForBlack(State.p2Board, nextMove, board)){
                    nextMove = State.p2Board;
                }
                System.out.println("Current state vs Next move");
                for (int i = 0; i < nextMove.length; i++) {
                    System.out.println(Arrays.toString(State.p2Board[i]) + "   " + Arrays.toString(nextMove[i]));

                }


                if (isCapture(State.p2Board, nextMove, board)){bcaptured++;
                    System.out.println("ITS ALIVE");}
                visibilityPreserver(-1, State.p1Board, State.p2Board, nextMove);

                State.p2Board = nextMove;
//                System.out.println("Total board before  update");
//                for (int i = 0; i < nextMove.length; i++) {
//                    System.out.println(Arrays.toString(board[i]));
//
//                }
                System.out.println("____");
                board = updateTotalBoard(board, State.p1Board, State.p2Board);
//                System.out.println("Total board after update");
//                for (int i = 0; i < nextMove.length; i++) {
//                    System.out.println(Arrays.toString(board[i]));
//
//                }
//                System.out.println("____");
            }
//            for (int i = 0; i < nextMove.length; i++) {
//                for (int j = 0; j < nextMove.length; j++) {
//                    System.out.print(State.p1Board[i][j]);
//                }
//                System.out.println(" ");
//            }
            gameBoard.setBoardState(board);

            // Switch turn
            playerOne = !playerOne;
        }
        if(!playerOne){
            System.out.println("White wins");
            return 1;
        } else {
            System.out.println("Black wins");
            return 0;
        }
//        System.out.println("terminated");
    }

    public static int simulateGameISMCTSAdvVSISMCTSAdv(Board gameBoard, int iterations, int depth, double UCTConst) throws InterruptedException {
        //int[][] board = initializeBoard();
        int[][] board = gameBoard.getBoardState();

//        ISMCTS ismcts = new ISMCTS(iterations, depth, UCTConst);

        ISMCTSAdv ismctsadv = new ISMCTSAdv(iterations, depth, UCTConst);

        int wcaptured = 0;
        int bcaptured = 0;

        boolean playerOne = true;

        int move = 0;

//        gameBoard.setPlayerTurn(true); // Set player one's turn before the game starts
//        gameBoard.setBoardState(board);

        //Board gameBoard = new Board(board); // Create an instance of the Board class

        while (!GameTerminate(board)) {
            AITest.wait(10);
            int[][] nextMove = new int[8][8];
            move++;
            System.out.println(move);
            if (playerOne) {
//                gameBoard.setPlayerTurn(true);
//                List<int[][]> possibleMoves = LegalBoardGenerator.generatorForWhite(State.p1Board);
//                System.out.println("for white: " + possibleMoves.size());
//
//                if (isLegalMoveForWhite(State.p1Board, nextMove, board)){
//                    int randomIndex = random.nextInt(possibleMoves.size());
//                    nextMove = possibleMoves.get(randomIndex);
//                } else {
//                    nextMove = State.p1Board;
//                }
//
//                isCapture(State.p1Board, nextMove, board);

                int[][] currState = LegalBoardGenerator.createCopy(State.p1Board);
                nextMove = ismctsadv.run(currState, move, wcaptured);
//                System.out.println("This is the move that has been chosen by mctsadv: ");
//                System.out.println(Arrays.deepToString(nextMove));
                if (!isLegalMoveForWhite(State.p1Board, nextMove, board)){
                    nextMove = State.p1Board;
                }
                System.out.println("Current state vs Next move");
                for (int i = 0; i < nextMove.length; i++) {
                    System.out.println(Arrays.toString(State.p1Board[i]) + "   " + Arrays.toString(nextMove[i]));

                }


                if (isCapture(State.p1Board, nextMove, board)){wcaptured++;}
                visibilityPreserver(-1, State.p1Board, State.p2Board, nextMove);

                State.p1Board = nextMove;
                board = updateTotalBoard(board, State.p1Board, State.p2Board);
                // Update the board state
            } else {
//                gameBoard.setPlayerTurn(false);
                // AI's turn
                int[][] currState = LegalBoardGenerator.createCopy(State.p2Board);
                nextMove = ismctsadv.run(currState, move, bcaptured);
//                System.out.println("This is the move that has been chosen by mctsadv: ");
//                System.out.println(Arrays.deepToString(nextMove));
                if (!isLegalMoveForBlack(State.p2Board, nextMove, board)){
                    nextMove = State.p2Board;
                }
//                System.out.println("Current state vs Next move");
//                for (int i = 0; i < nextMove.length; i++) {
//                    System.out.println(Arrays.toString(State.p2Board[i]) + "   " + Arrays.toString(nextMove[i]));
//
//                }


                if (isCapture(State.p2Board, nextMove, board)){bcaptured++;}
                visibilityPreserver(-1, State.p1Board, State.p2Board, nextMove);

                State.p2Board = nextMove;
//                System.out.println("Total board before  update");
//                for (int i = 0; i < nextMove.length; i++) {
//                    System.out.println(Arrays.toString(board[i]));
//
//                }
//                System.out.println("____");
                board = updateTotalBoard(board, State.p1Board, State.p2Board);
//                System.out.println("Total board after update");
//                for (int i = 0; i < nextMove.length; i++) {
//                    System.out.println(Arrays.toString(board[i]));
//
//                }
//                System.out.println("____");
            }
//            for (int i = 0; i < nextMove.length; i++) {
//                for (int j = 0; j < nextMove.length; j++) {
//                    System.out.print(State.p1Board[i][j]);
//                }
//                System.out.println(" ");
//            }
            gameBoard.setBoardState(board);

            // Switch turn
            playerOne = !playerOne;
        }
        if(!playerOne){
            System.out.println("White wins");
            return 1;
        } else {
            System.out.println("Black wins");
            return 0;
        }
//        System.out.println("terminated");
    }






    public static boolean isCapture(int[][] playersCurrentPerspective, int[][] playersMove, int[][] totalBoardBeforeMove){
        for (int i = 0; i < playersMove.length; i++) {
            for (int j = 0; j < playersMove[0].length; j++) {
                if (playersCurrentPerspective[i][j] == 1){
                    if(j == 0){
                        if ((playersMove[i][j] == 0 && playersMove[i-1][j+1] == 1 && totalBoardBeforeMove[i-1][j+1] == -1)){
//                            System.out.println("Capture for white!");
                            State.p2Board[i-1][j+1] = 1;
                            return true;
                        }
                    } else if (j == 7){
                        if((playersMove[i][j] == 0 && playersMove[i-1][j-1] == 1 && totalBoardBeforeMove[i-1][j-1] == -1)){
//                            System.out.println("Capture for white!");

                            State.p2Board[i-1][j-1] = 1;
                            return true;

                        }
                    } else {
                        if((playersMove[i][j] == 0 && playersMove[i-1][j-1] == 1 && totalBoardBeforeMove[i-1][j-1] == -1)){
//                            System.out.println("Capture for white!");

                            State.p2Board[i-1][j-1] = 1;
                            return true;

                        } else if ((playersMove[i][j] == 0 && playersMove[i-1][j+1] == 1 && totalBoardBeforeMove[i-1][j+1] == -1)){
//                            System.out.println("Capture for white!");
                            State.p2Board[i-1][j+1] = 1;
                            return true;

                        }
                    }

                } else if (playersCurrentPerspective[i][j] == -1){
                    if(j == 0){
                        if((playersMove[i][j] == 0 && playersMove[i+1][j+1] == -1 && totalBoardBeforeMove[i+1][j+1] == 1)){
//                            System.out.println("Capture for black!");

                            State.p1Board[i+1][j+1] = -1;
                            return true;

                        }
                    } else if (j == 7){
                        if ((playersMove[i][j] == 0 && playersMove[i+1][j-1] == -1 && totalBoardBeforeMove[i+1][j-1] == 1)){
//                            System.out.println("Capture for black!");
                            State.p1Board[i+1][j-1] = -1;
                            return true;

                        }
                    } else {
//                        System.out.println(i + " " + j);
                        if((playersMove[i][j] == 0 && playersMove[i+1][j-1] == -1 && totalBoardBeforeMove[i+1][j-1] == 1)){
//                            System.out.println("Capture for black!");

                            State.p1Board[i+1][j-1] = -1;
                            return true;

                        } else if ((playersMove[i][j] == 0 && playersMove[i+1][j+1] == -1 && totalBoardBeforeMove[i+1][j+1] == 1)){
//                            System.out.println("Capture for black!");

                            State.p1Board[i+1][j+1] = -1;
                            return true;

                        }
                    }
                }
            }
        }
        return false;
    }


    public static boolean isLegalMoveForWhite(int[][] playersCurrentPerspective, int[][] playersMove, int[][] totalBoardBeforeMove){
        for (int i = 0; i < playersMove.length; i++) {
            for (int j = 0; j < playersMove[0].length; j++) {
                if (playersCurrentPerspective[i][j] == 1 && playersMove[i][j] == 0 && playersMove[i-1][j] == 1 && totalBoardBeforeMove[i-1][j] == -1){
                    State.p1Board[i-1][j] = -1;
                    return false;
                }
            }
        }

        return true;
    }
    public static boolean isLegalMoveForBlack(int[][] playersCurrentPerspective, int[][] playersMove, int[][] totalBoardBeforeMove){
        for (int i = 0; i < playersMove.length; i++) {
            for (int j = 0; j < playersMove[0].length; j++) {
                if (playersCurrentPerspective[i][j] == -1 && playersMove[i][j] == 0 && playersMove[i+1][j] == -1 && totalBoardBeforeMove[i+1][j] == 1){
                    State.p2Board[i+1][j] = 1;
                    return false;
                }
            }
        }

        return true;
    }

    public static int[][] updateTotalBoard(int[][] total, int[][] p1, int[][] p2){
        int player1 = 1;
        int player2 = -1;

        for (int i = 0; i < total.length; i++) {
            for (int j = 0; j < total[0].length; j++) {
                if(p1[i][j] != total[i][j] && (p1[i][j] == player1 || total[i][j] == player1)){
                    total[i][j] = p1[i][j];
                }
                if(p2[i][j] != total[i][j] && (p2[i][j] == player2 || total[i][j] == player2)){
                    total[i][j] = p2[i][j];
                }
            }
        }
//        for (int i = 0; i < total.length; i++) {
//            for (int j = 0; j < total.length; j++) {
//                total[i][j] =0;
//                if(p1[i][j] != 0){
//                    total[i][j] = p1[i][j];
//                }
//                if(p2[i][j] != 0){
//                    total[i][j] = p2[i][j];
//                }
//            }
//        }
        return total;
    }

//    public static void visibilityPreserver(int[][] currentBud, int[][] currentOpp, int[][] nextOpp){
//        int player1 = 1;
//        int player2 = -1;
//        boolean isOurBudThere = false;
//        ArrayList<Integer> pos = new ArrayList<>();
//
//
//        for (int i = 0; i < currentBud.length; i++) {
//            for (int j = 0; j < currentBud[0].length; j++) {
//                if((currentOpp[i][j] != nextOpp[i][j])){
//                    pos.add(i);
//                    pos.add(j);
//                    if(currentBud[i][j] == player2){
//                        isOurBudThere = true;
//                    }
//                }
//
////                if(p2[i][j] != total[i][j] && (p2[i][j] == player2 || total[i][j] == player2)){
////                    total[i][j] = p2[i][j];
////                }
//            }
//        }
//        if (isOurBudThere){
//            State.p1Board[pos.get(0)][pos.get(1)] = nextOpp[pos.get(0)][pos.get(1)];
//            State.p1Board[pos.get(2)][pos.get(3)] = nextOpp[pos.get(2)][pos.get(3)];
//        }

    public static void visibilityPreserver(int player, int[][] currentBud, int[][] currentOpp, int[][] nextOpp) {
        boolean isOurBudThere = false;
        ArrayList<Integer> pos = new ArrayList<>();

        for (int i = 0; i < currentBud.length; i++) {
            for (int j = 0; j < currentBud[0].length; j++) {
                if (currentOpp[i][j] != nextOpp[i][j]) {
                    pos.add(i);
                    pos.add(j);
                    if (currentBud[i][j] == player) {
                        isOurBudThere = true;
                    }
                }
            }
        }

        if (isOurBudThere && pos.size() == 4) {
            int firstPawnRow = pos.get(0);
            int firstPawnCol = pos.get(1);
            int secondPawnRow = pos.get(2);
            int secondPawnCol = pos.get(3);

            if(player == -1) {
                State.p1Board[firstPawnRow][firstPawnCol] = nextOpp[firstPawnRow][firstPawnCol];
                State.p1Board[secondPawnRow][secondPawnCol] = nextOpp[secondPawnRow][secondPawnCol];
            }else{
                State.p2Board[firstPawnRow][firstPawnCol] = nextOpp[firstPawnRow][firstPawnCol];
                State.p2Board[secondPawnRow][secondPawnCol] = nextOpp[secondPawnRow][secondPawnCol];
            }
        }
    }

}
