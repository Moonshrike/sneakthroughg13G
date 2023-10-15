package TheGame.AlphaVersion;

import TheGame.AlphaVersion.SNBoard.ChessBoard;

import java.util.Scanner;

public class GameLoop {

    public static String currentPlayer;

    public static void main(String[] args) throws CloneNotSupportedException {
        ChessBoard cb = new ChessBoard();
        gameLoop(cb);
    }

    public static void gameLoop(ChessBoard cb) throws CloneNotSupportedException {
        Scanner gamer = new Scanner(System.in);
        String pawnToMove = "";
        String whereToMove = "";

        int iter = 0;

        while (true){
            cb.showBoard(iter%2);

            if (iter % 2 == 0) {
                System.out.println("Player no 1 goes");
                System.out.print("Pick a pawn location to move it: ");
                pawnToMove = gamer.nextLine();
                System.out.print("Pick a square to move to: ");
                whereToMove = gamer.nextLine();
                cb.movePiece(cb.player1, pawnToMove, whereToMove);
            } else {
                System.out.println("Player no 2 goes");

                System.out.print("Pick a pawn location to move it: ");
                pawnToMove = gamer.nextLine();
                System.out.print("Pick a square to move to: ");
                whereToMove = gamer.nextLine();
                cb.movePiece(cb.player2, pawnToMove, whereToMove);
            }
            iter++;
        }
    }
}
