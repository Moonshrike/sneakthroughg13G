package TheGame.GUI;

import javax.swing.*;

import TheGame.GameLoop.GameLoop;
import TheGame.GameLoop.Loop;
import TheGame.GameLoop.State;
import TheGame.GameLoop.menu;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.util.Arrays;

public class GUI extends JPanel {
    private JFrame window;
    private int size;
    private ImageIcon blackPawnIcon;
    private ImageIcon whitePawnIcon;
    private int pawnWidth;
    private int pawnHeight;
    private int xOffsetPawn;
    private int yOffsetPawn;
    int[][] board = new int[8][8];
    private int draggedPawnX = -1;
    private int draggedPawnY = -1;
    private boolean isDragging = false;
    private ImageIcon draggedPawnImage = null;
    private Point currentMousePosition = new Point();
    private int draggedPawnValue = 0;
    private int initialPos = 0;

    public boolean stoppingCondition = false;
    private PawnMovement pawnMovement;

    public GUI(int x, int y, int _size) {

        pawnMovement = new PawnMovement();

        size = _size;
        setPreferredSize(new Dimension(x * size, y * size));
        blackPawnIcon = new ImageIcon("src/main/java/TheGame/GUI/black_pawn.png");
        whitePawnIcon = new ImageIcon("src/main/java/TheGame/GUI/white_pawn.png");
        pawnWidth = blackPawnIcon.getIconWidth();
        pawnHeight = blackPawnIcon.getIconHeight();
        xOffsetPawn = (70 - pawnWidth) / 2;
        yOffsetPawn = (70 - pawnHeight) / 2;
        window = new JFrame("Chessboard with Pawns");
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setResizable(true);
        window.add(this);
        window.pack();
        window.setVisible(true);

        this.movements();

    }

    public void movements() {
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                currentMousePosition = e.getPoint();
                int col = (e.getX() - (getWidth() - 560) / 2) / 70;
                int row = (e.getY() - (getHeight() - 560) / 2) / 70;
                if (col >= 0 && col < 8 && row >= 0 && row < 8 && board[row][col] != 0
                        && State.totalBoard[row][col] != 0) {
                    draggedPawnX = col;
                    draggedPawnY = row;
                    isDragging = true;
                    draggedPawnValue = board[draggedPawnY][draggedPawnX];
                    initialPos = draggedPawnValue;
                    board[draggedPawnY][draggedPawnX] = 0;
                    State.totalBoard[draggedPawnY][draggedPawnX] = 0;

                    if (draggedPawnValue == -1) {
                        draggedPawnImage = blackPawnIcon;
                    } else if (draggedPawnValue == 1) {
                        draggedPawnImage = whitePawnIcon;
                    }
                    repaint();
                }
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                if (isDragging) {
                    int col = (e.getX() - (getWidth() - 560) / 2) / 70;
                    int row = (e.getY() - (getHeight() - 560) / 2) / 70;

                    if (draggedPawnValue == -1) {
                        if (pawnMovement.isValidMoveBlack(board, draggedPawnX, draggedPawnY, col, row) && Loop.iter%2 == 0) {
                            stoppingCondition = true;
                            if (State.totalBoard[row][col] == 0) {
                                board[row][col] = draggedPawnValue;
                                State.totalBoard[row][col] = draggedPawnValue;
                                if (State.p1Board[draggedPawnY][draggedPawnX] == draggedPawnValue){
                                    State.p1Board[row][col] = draggedPawnValue;
                                    State.p1Board[draggedPawnY][draggedPawnX] = 0;

                                }
                            } else {
                                // Handle capturing opponent's pawn here
                                // Set the new position to black pawn
                                if (col - draggedPawnX == 0) {
                                    board[draggedPawnY][draggedPawnX] = draggedPawnValue;
                                    State.totalBoard[draggedPawnY][draggedPawnX] = draggedPawnValue;
                                    State.p1Board[draggedPawnY][draggedPawnX] = draggedPawnValue;

                                } else { // Else remove opponents pawn and place black pawn on that position
                                    if (State.p1Board[draggedPawnY][draggedPawnX] == -1){
                                        State.p1Board[draggedPawnY][draggedPawnX] = 0;
                                        State.totalBoard[row][col] = -1;
                                        State.p1Board[row][col] = -1;
                                        State.p2Board[row][col] = -1;
                                    } else {
                                        State.totalBoard[row][col] = -1;
                                        State.p1Board[row][col] = -1;
                                        State.p2Board[row][col] = -1;
                                    }
                                }
                            }
                        } else {

                            board[draggedPawnY][draggedPawnX] = initialPos;
                            State.totalBoard[draggedPawnY][draggedPawnX] = initialPos;
//                            State.p1Board[draggedPawnY][draggedPawnX] = initialPos;


                        }
                    } else if (draggedPawnValue == 1) {
                        if (pawnMovement.isValidMoveWhite(board, draggedPawnX, draggedPawnY, col, row) && Loop.iter%2 == 1) {
                            stoppingCondition = true;
                            if (State.totalBoard[row][col] == 0) {
                                board[row][col] = draggedPawnValue;
                                State.totalBoard[row][col] = draggedPawnValue;
                                if (State.p2Board[draggedPawnY][draggedPawnX] == draggedPawnValue){
                                    State.p2Board[row][col] = draggedPawnValue;
                                    State.p2Board[draggedPawnY][draggedPawnX] = 0;
                                }

                            } else {
                                // Handle capturing opponent's pawn here
                                // Set the new position to white pawn
                                if (col - draggedPawnX == 0) {
                                    board[draggedPawnY][draggedPawnX] = draggedPawnValue;
                                    State.totalBoard[draggedPawnY][draggedPawnX] = draggedPawnValue;
                                    State.p2Board[draggedPawnY][draggedPawnX] = draggedPawnValue;


                                } else { // Else remove opponents pawn and place white pawn on that position
                                    if (State.p2Board[draggedPawnY][draggedPawnX] == 1){
                                        State.p2Board[draggedPawnY][draggedPawnX] = 0;
                                        State.totalBoard[row][col] = 1;
                                        State.p1Board[row][col] = 1;
                                        State.p2Board[row][col] = 1;
                                    } else {
                                        State.totalBoard[row][col] = 1;
                                        State.p1Board[row][col] = 1;
                                        State.p2Board[row][col] = 1;
                                    }

                                }
                            }
                        } else {

                            board[draggedPawnY][draggedPawnX] = initialPos;
                            State.totalBoard[draggedPawnY][draggedPawnX] = initialPos;
//                            State.p2Board[draggedPawnY][draggedPawnX] = initialPos;

                        }
                    }

                    draggedPawnValue = 0;
                    draggedPawnImage = null;
                    isDragging = false;
                    repaint();
                }
            }
        });

        addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                currentMousePosition = e.getPoint();
                repaint();
            }
        });



    // Add a game loop to continuously check for game termination
    new Thread(() -> {
        while (true) {
            if (checkGameTermination()) {
                // Terminate the game and close the window
                window.dispose();

                break; // Exit the loop
            }
        }
    }).start();


    }

    @Override
    public void paintComponent(Graphics g) {
        Graphics2D localGraphics2D = (Graphics2D) g;

        // Clear the background
        localGraphics2D.setColor(new Color(250, 243, 224));
        localGraphics2D.fill(getVisibleRect());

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

        // Draw the pawns on the board
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                addPawn(i, j, localGraphics2D, xOffset, yOffset);
            }
        }

        // Draw the pawn being dragged
        if (isDragging && draggedPawnImage != null) {
            int x = currentMousePosition.x - pawnWidth / 2;
            int y = currentMousePosition.y - pawnHeight / 2;
            draggedPawnImage.paintIcon(this, g, x, y);
        }
    }

    public void setState(int[][] board) {
        this.board = board;
        repaint();
    }

    public int[][] getBoard() {
        return board;
    }

    public void showTUIBoard() {
        for (int[] row : State.totalBoard) {
            System.out.println(Arrays.toString(row));
        }
    }

    // public void addPawnBlack(int x, int y, Graphics2D localGraphics2D, int
    // xOffset, int yOffset) {
    // if (board[x][y] == -1) {
    // blackPawnIcon.paintIcon(this, localGraphics2D, xOffset + y * 70 +
    // xOffsetPawn,
    // yOffset + x * 70 + yOffsetPawn);
    // }
    // }

    // public void addPawnWhite(int x, int y, Graphics2D localGraphics2D, int
    // xOffset, int yOffset) {
    // if (board[x][y] == 1) {
    // whitePawnIcon.paintIcon(this, localGraphics2D, xOffset + y * 70 +
    // xOffsetPawn,
    // yOffset + x * 70 + yOffsetPawn);
    // }
    // }

    // Helper method to draw a pawn on the board
    public void addPawn(int x, int y, Graphics2D localGraphics2D, int xOffset, int yOffset) {
        if (board[x][y] == -1) {
            blackPawnIcon.paintIcon(this, localGraphics2D, xOffset + y * 70 + xOffsetPawn,
                    yOffset + x * 70 + yOffsetPawn);
        } else if (board[x][y] == 1) {
            whitePawnIcon.paintIcon(this, localGraphics2D, xOffset + y * 70 + xOffsetPawn,
                    yOffset + x * 70 + yOffsetPawn);
        }
    }

    public boolean checkGameTermination() {
        if (pawnMovement.GameTerminate(State.totalBoard)==1) {
            
            JOptionPane.showMessageDialog(this, "Game Over! White Wins! ", "Game Over", JOptionPane.INFORMATION_MESSAGE);
            window.dispose();
            return true;
        }
        else if (pawnMovement.GameTerminate(State.totalBoard)==2) {
            JOptionPane.showMessageDialog(this, "Game Over! Black Wins!", "Game Over", JOptionPane.INFORMATION_MESSAGE);
            window.dispose();
            return true;
        }
        return false;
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

        GUI ui = new GUI(30, 30, 30);
        ui.setState(board);
    }
}