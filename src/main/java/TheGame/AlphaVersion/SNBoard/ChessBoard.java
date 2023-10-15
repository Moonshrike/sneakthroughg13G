package TheGame.AlphaVersion.SNBoard;

import TheGame.AlphaVersion.Pieces.Pawn;
import TheGame.AlphaVersion.Player.Player;

import java.util.Hashtable;

public class ChessBoard {
    final public Player player1;
    final public Player player2;
    final private int dim = 8;
    final static public String[] cols = new String[] { "a", "b", "c", "d", "e", "f", "g", "h" };
    final private Square[][] board = new Square[dim][dim];

    public Hashtable<Integer, Player> playerSet = new Hashtable<>();

    public static void main(String[] args) {
        ChessBoard cb = new ChessBoard();
        System.out.println((cb.player1.getPiecePool()[0].getId()));
    }

    public ChessBoard(){

        this.player1 = new Player("1");
        this.player2 = new Player("2");
        this.playerSet.put(0, this.player1);
        this.playerSet.put(1, this.player2);
        for (int i = 0; i < this.dim; i++) {
            for (int j = 0; j < this.dim; j++) {
                this.board[j][i] = new Square(cols[i] + (j + 1));
                if (j == 0) {
                    this.player1.assignPawnID(this.board[j][i].getSquareName(), this.player1.getPiecePool()[8 + i]);
                    this.board[j][i].setPiece(this.player1.getPiece(this.board[j][i].getSquareName()));
                }
                if (j == 1) {
                    this.player1.assignPawnID(this.board[j][i].getSquareName(), this.player1.getPiecePool()[i]);
                    this.board[j][i].setPiece(this.player1.getPiece(this.board[j][i].getSquareName()));
                }
                if (j == 6) {
                    this.player2.assignPawnID(this.board[j][i].getSquareName(), this.player2.getPiecePool()[i]);
                    this.board[j][i].setPiece(this.player2.getPiece(this.board[j][i].getSquareName()));
                }
                if (j == 7) {
                    this.player2.assignPawnID(this.board[j][i].getSquareName(), this.player2.getPiecePool()[8 + i]);
                    this.board[j][i].setPiece(this.player2.getPiece(this.board[j][i].getSquareName()));
                }
            }
        }
    }

    public void movePiece(Player player, String from, String to) throws CloneNotSupportedException {
        Pawn piece = player.getPiece(from);
        player.assignPawnID(to, piece);
        for (int i = 0; i < this.dim; i++) {
            for (int j = 0; j < this.dim; j++) {
                if (this.board[j][i].getSquareName().equals(from)) {
                    this.board[j][i].removePiece();
                }

                if (this.board[j][i].getSquareName().equals(to)) {
                    this.board[j][i].setPiece(piece);
                }
            }
        }
    }

    public Square getSquare(String name) {
        for (int i = 0; i < this.dim; i++) {
            for (int j = 0; j < this.dim; j++) {
                this.board[j][i] = new Square(cols[i] + (j + 1));
                if (this.board[j][i].getSquareName().equals(name)) {
                    return this.board[j][i];
                }
            }
        }
        return null;
    }

    public void initialPositioning() {
        for (int i = 0; i < dim; i++) {
            // this.board[0][i] = new Square(cols[i] + (j+1));
        }
        for (int i = 0; i < dim; i++) {
            // this.board[7][i]
        }
    }

    public void showBoard(int move){

        System.out.println("   a   b   c   d   e   f   g   h");
        for (int i = 0; i < this.dim; i++) {
            // System.out.println("+ + + + + + + + +");
            System.out.print((i + 1) + "|");
            for (int j = 0; j < this.dim; j++) {
                System.out.print( this.board[i][j].showPiece(playerSet.get(move)) + "|");
            }
            System.out.println();
        }
        // System.out.println("+ + + + + + + + +");

    }
}
