package TheGame.AIPlayer;

import java.util.ArrayList;
import java.util.Arrays;

public class LegalBoardGenerator {
    public static void main(String[] args) {
        int[][] board = {
                { -1, -1, -1, -1, -1, -1, -1, -1 },
                { -1, -1, -1, -1, -1, -1, -1, -1 },
                { 0, 0, 0, 0, 0, 0, 0, 0 },
                { 0, 0, 0, 0, 0, 0, 0, 0 },
                { 0, 0, 0, 0, 0, 0, 0, 0 },
                { 0, 0, 0, 0, 0, 0, 0, 0 },
                { 1, 1, 1, 1, 1, 1, 1, 1 },
                { 1, 1, 1, 1, 1, 1, 1, 1 }
        };
//        ArrayList<int[][]> x = LegalBoardGenerator.generator(board);

//        for (int i = 0; i < x.size(); i++) {
//            for (int j = 0; j < x.get(i).length; j++) {
//                System.out.println(Arrays.toString(x.get(i)[j]));
//            }
//            System.out.println();
//        }


    }

    public static int outcome(int[][] board) {
        int numRows = board.length;
        int numCols = board[0].length;

        // Check if any white pawn reached row 0
        for (int col = 0; col < numCols; col++) {
            if (board[0][col] == 1) {
                return 1;

            }
        }

        // Check if any black pawn reached row 7
        for (int col = 0; col < numCols; col++) {
            if (board[numRows - 1][col] == -1) {

                return -1;
            }
        }

        return 0;
    }

    public static ArrayList<int[][]> generatorForWhite(int[][] initPos){
        ArrayList<int[][]> result = new ArrayList<>();

        for (int i = 0; i < initPos.length; i++) {
            for (int j = 0; j < initPos.length; j++) {
//                System.out.print(initPos[i][j]);
                if(initPos[i][j] == 1 && i == 0){result.add(initPos); return result;}

                if(initPos[i][j] == 1){
//                    System.out.println("trigger");

//                    System.out.println(i + " " + j);
                        if ((j == 0)) {
                            int[][] boardToBeAdded = createCopy(initPos);

                            if ((initPos[i - 1][j] != 1) && (initPos[i - 1][j] != -1)) {
                                boardToBeAdded = createCopy(initPos);
                                boardToBeAdded[i][j] = 0;
                                boardToBeAdded[i - 1][j] = 1;
                                result.add(boardToBeAdded);
                            }
                            if ((initPos[i - 1][j + 1] != 1)) {
                                boardToBeAdded = createCopy(initPos);
                                boardToBeAdded[i][j] = 0;
                                boardToBeAdded[i - 1][j + 1] = 1;
                                result.add(boardToBeAdded);
                            }


                        } else if ((j == 7)) {
                            int[][] boardToBeAdded = createCopy(initPos);


                            if ((initPos[i - 1][j] != 1) && (initPos[i - 1][j] != -1)) {
                                boardToBeAdded = createCopy(initPos);
                                boardToBeAdded[i][j] = 0;
                                boardToBeAdded[i - 1][j] = 1;
                                result.add(boardToBeAdded);
                            }
                            if ((initPos[i - 1][j - 1] != 1)) {
                                boardToBeAdded = createCopy(initPos);
                                boardToBeAdded[i][j] = 0;
                                boardToBeAdded[i - 1][j - 1] = 1;
                                result.add(boardToBeAdded);
                            }


                        } else {
                            int[][] boardToBeAdded = createCopy(initPos);

                            if ((initPos[i - 1][j] != 1) && (initPos[i - 1][j] != -1)) {
                                boardToBeAdded = createCopy(initPos);
                                boardToBeAdded[i][j] = 0;
                                boardToBeAdded[i - 1][j] = 1;
                                result.add(boardToBeAdded);
                            }
                            if ((initPos[i - 1][j - 1] != 1)) {
                                boardToBeAdded = createCopy(initPos);
                                boardToBeAdded[i][j] = 0;
                                boardToBeAdded[i - 1][j - 1] = 1;
                                result.add(boardToBeAdded);
                            }
                            if ((initPos[i - 1][j + 1] != 1)) {
                                boardToBeAdded = createCopy(initPos);
                                boardToBeAdded[i][j] = 0;
                                boardToBeAdded[i - 1][j + 1] = 1;
                                result.add(boardToBeAdded);
                            }
                        }
                }
            }
//            System.out.println();
        }
        return result;
    }
    public static ArrayList<int[][]> generatorForBlack(int[][] initPos){
        ArrayList<int[][]> result = new ArrayList<>();

        for (int i = 0; i < initPos.length; i++) {
            for (int j = 0; j < initPos.length; j++) {
//                System.out.print(initPos[i][j]);
                if(initPos[i][j] == -1 && i == 7){result.add(initPos); return result;}
                if(initPos[i][j] == -1 ){
                    if((j == 0)){
                        int[][] boardToBeAdded = createCopy(initPos);

                        if((initPos[i+1][j] != -1) && ((initPos[i+1][j] != 1))){
                            boardToBeAdded = createCopy(initPos);
                            boardToBeAdded[i][j] = 0;
                            boardToBeAdded[i + 1][j] = -1;
                            result.add(boardToBeAdded);
                        }
                        if((initPos[i+1][j + 1] != -1)){
                            boardToBeAdded = createCopy(initPos);
                            boardToBeAdded[i][j] = 0;
                            boardToBeAdded[i + 1][j + 1] = -1;
                            result.add(boardToBeAdded);
                        }


                    } else if ((j == 7)){
                        int[][] boardToBeAdded = createCopy(initPos);

                        if((initPos[i+1][j] != -1) && ((initPos[i+1][j] != 1))){
                            boardToBeAdded = createCopy(initPos);
                            boardToBeAdded[i][j] = 0;
                            boardToBeAdded[i + 1][j] = -1;
                            result.add(boardToBeAdded);
                        }
                        if((initPos[i+1][j - 1] != -1)){
                            boardToBeAdded = createCopy(initPos);
                            boardToBeAdded[i][j] = 0;
                            boardToBeAdded[i + 1][j - 1] = -1;
                            result.add(boardToBeAdded);
                        }


                    } else {
                        int[][] boardToBeAdded = createCopy(initPos);
                        if ((initPos[i+1][j] != -1) && ((initPos[i+1][j] != 1))){
                            boardToBeAdded = createCopy(initPos);
                            boardToBeAdded[i][j] = 0;
                            boardToBeAdded[i + 1][j] = -1;
                            result.add(boardToBeAdded);
                        }
                        if ((initPos[i+1][j - 1] != -1)){
                            boardToBeAdded = createCopy(initPos);
                            boardToBeAdded[i][j] = 0;
                            boardToBeAdded[i + 1][j - 1] = -1;
                            result.add(boardToBeAdded);
                        }
                        if ((initPos[i+1][j + 1] != -1)){
                            boardToBeAdded = createCopy(initPos);
                            boardToBeAdded[i][j] = 0;
                            boardToBeAdded[i + 1][j + 1] = -1;
                            result.add(boardToBeAdded);
                        }
                    }
                }
            }
//            System.out.println();
        }
        return result;
    }

    public static int[][] createCopy(int[][] original) {
        int[][] copy = new int[original.length][original[0].length];
        for (int i = 0; i < original.length; i++) {
            System.arraycopy(original[i], 0, copy[i], 0, original[i].length);
        }
        return copy;
    }

}
