package TheGame.AIPlayer;

import javax.swing.*;
import java.awt.*;

public class Board extends JPanel {

    private int[][] board;

    private ImageIcon blackPawnIcon;
    private ImageIcon whitePawnIcon;
    private int pawnWidth;
    private int pawnHeight;
    private int xOffsetPawn;
    private int yOffsetPawn;

    private boolean isPlayerOneTurn = true;

    public Board(int[][] board) {
        this.board = board;

        blackPawnIcon = new ImageIcon("src/main/java/TheGame/GUI/black_pawn.png");
        whitePawnIcon = new ImageIcon("src/main/java/TheGame/GUI/white_pawn.png");
        pawnWidth = blackPawnIcon.getIconWidth();
        pawnHeight = blackPawnIcon.getIconHeight();
        xOffsetPawn = (70 - pawnWidth) / 2;
        yOffsetPawn = (70 - pawnHeight) / 2;

        JFrame window = new JFrame("Chessboard");
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setResizable(true);
        window.add(this);
        window.pack();
        window.setVisible(true);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);


        if (board == null) {
            System.out.println("Board is null!");
            return;
        }
        
        Graphics2D localGraphics2D = (Graphics2D) g;

        // Calculate offsets to center the board
        int xOffset = (getWidth() - 560) / 2;
        int yOffset = (getHeight() - 560) / 2;
        


        // Draw the chessboard
        Color darkSquareColor = new Color(184, 139, 74);
        Color lightSquareColor = new Color(227, 193, 111);
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                localGraphics2D.setColor((i + j) % 2 == 0 ? darkSquareColor : lightSquareColor);
                localGraphics2D.fillRect(xOffset + j * 70, yOffset + i * 70, 70, 70);
            }
        }

    //     // Draw the pawns on the board
    //     for (int i = 0; i < board.length; i++) {
    //         for (int j = 0; j < board[i].length; j++) {
    //             //addPawn(i, j, localGraphics2D, xOffset, yOffset);
    //             addPawn(i, j, localGraphics2D, xOffset, yOffset);

    //         }
    //     }

    //     if (board == null) {
    //         System.out.println("Board is null!");
    //         return;
    //     }
    // }


    // Draw the pawns on the board based on whose turn it is
    for (int i = 0; i < board.length; i++) {
        for (int j = 0; j < board[i].length; j++) {
            if (isPlayerOneTurn && board[i][j] == -1) {
                addPawn(i, j, localGraphics2D, xOffset, yOffset);
            } else if (!isPlayerOneTurn && board[i][j] == 1) {
                addPawn(i, j, localGraphics2D, xOffset, yOffset);
            }
        }
    }

    if (board == null) {
        System.out.println("Board is null!");
        return;
    }
}

    // Helper method to draw a pawn on the board
    private void addPawn(int x, int y, Graphics2D localGraphics2D, int xOffset, int yOffset) {
        if (board[x][y] == -1) {
            blackPawnIcon.paintIcon(this, localGraphics2D, xOffset + y * 70 + xOffsetPawn,
                    yOffset + x * 70 + yOffsetPawn);
        } else if (board[x][y] == 1) {
            whitePawnIcon.paintIcon(this, localGraphics2D, xOffset + y * 70 + xOffsetPawn,
                    yOffset + x * 70 + yOffsetPawn);
        }
    }


    public void setPlayerTurn(boolean isPlayerOneTurn) {
        this.isPlayerOneTurn = isPlayerOneTurn;
        repaint(); // Trigger repaint to update the UI with the new player's turn
    }
    

    public void setBoardState(int[][] newBoardState) {
        this.board = newBoardState;
        repaint(); // Trigger repaint to update the UI with the new state
    }

    public int[][] getBoardState() {
        return board;
    }


    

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

        SwingUtilities.invokeLater(() -> new Board(board));
    }
}
