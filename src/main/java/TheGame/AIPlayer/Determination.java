package TheGame.AIPlayer;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

import TheGame.GameLoop.State;

public class Determination {

    public static int numberOfMoves;

    public static void main(String[] args) {
        newBoardStates();
    }


    public static void newBoardStates() {
        int number = 1000;
        List<int[][]> possibleStates = new ArrayList<>();

        // int possibleMoves = 10;
        for (int i = 0; i < number; i++) {
            int[][] possibleBoard = State.totalBoard;
            makeBoard(possibleBoard);
//             System.out.println(Arrays.deepToString(possibleBoard));
            possibleStates.add(possibleBoard);
        }
    }

    public static int[][] makeBoard(int[][] possibleBoard) {

        for (int i = 0; i < numberOfMoves; i++) {
            List<Move> availableMoves = getAvailableMoves(possibleBoard);

            if (!availableMoves.isEmpty()) {
                Random random = new Random();
                int randomIndex = random.nextInt(availableMoves.size());
                Move randomMove = availableMoves.get(randomIndex);

                // Apply the random move to the board
                applyMove(randomMove, possibleBoard);

            } else {
                // Handle the case when there are no available moves
                break; // Exit the loop if there are no more moves
            }
        }

        return possibleBoard;

    }

    public static List<Move> getAvailableMoves(int[][] possibleBoard) {
        List<Move> availableMoves = new ArrayList<>();

        for (int row = 0; row < possibleBoard.length; row++) {
            for (int col = 0; col < possibleBoard[row].length; col++) {
                // Pawn pawn = possibleBoard[row][col];
                if (possibleBoard[row][col] == -1) {
                    // Check forward move
                    int forwardRow = row + 1;

                    if (isValidMove(possibleBoard, forwardRow, col)) {
                        availableMoves.add(new Move(row, col, forwardRow, col));
                    }

                    // Check diagonal moves
                    int diagonalColLeft = col - 1;
                    int diagonalColRight = col + 1;
                    if (isValidMove(possibleBoard, forwardRow, diagonalColLeft)) {
                        availableMoves.add(new Move(row, col, forwardRow, diagonalColLeft));
                    }
                    if (isValidMove(possibleBoard, forwardRow, diagonalColRight)) {
                        availableMoves.add(new Move(row, col, forwardRow, diagonalColRight));
                    }
                }
            }
        }

        return availableMoves;
    }

    public static boolean isValidMove(int[][] board, int endX, int endY) {
        // Check if the move is within the board bounds
        if (endX < 0 || endX >= 8 || endY < 0 || endY >= 8) {
            return false;
        }

        if (board[endY][endX] == 0 || board[endY][endX] == 1) {
            // Diagonal down left, and destination is empty
            return true;
        } else if (board[endY][endX] == 0
                || board[endY][endX] == 1) {
            // Down (Black), and destination is empty
            return true;
        } else if (board[endY][endX] == 0
                || State.totalBoard[endY][endX] == 1) {
            // Diagonal down right, and destination is empty
            return true;
        }

        return false;
    }

    public static int[][] applyMove(Move move, int[][] board) {
        int fromRow = move.getFromRow();
        int fromCol = move.getFromCol();
        int toRow = move.getToRow();
        int toCol = move.getToCol();

        int pawn = board[fromRow][fromCol];

        // Move the pawn from the source position to the destination position
        board[fromRow][fromCol] = 0; // Empty the source position
        board[toRow][toCol] = pawn; // Place the pawn in the destination position

        return board;
    }

}
