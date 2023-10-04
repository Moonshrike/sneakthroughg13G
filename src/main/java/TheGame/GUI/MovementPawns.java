package TheGame.GUI;

import javax.swing.*;

import TheGame.GameLoop.GameLoop;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;

public class MovementPawns extends JPanel {
    // UI components and board settings
    private JFrame window;
    private int size;
    private ImageIcon blackPawnIcon;
    private ImageIcon whitePawnIcon;
    private int pawnWidth;
    private int pawnHeight;
    private int xOffsetPawn;
    private int yOffsetPawn;
    int[][] board = new int[8][8];

    // Dragging related variables
    private int draggedPawnX = -1;
    private int draggedPawnY = -1;
    private boolean isDragging = false;
    private ImageIcon draggedPawnImage = null;
    private Point currentMousePosition = new Point();
    private int draggedPawnValue = 0;
    private int initialPos = 0;

    public MovementPawns(int x, int y, int _size) {
        size = _size;
        setPreferredSize(new Dimension(x * size, y * size));

        // Initialize pawn images
        blackPawnIcon = new ImageIcon("src\\main\\java\\TheGame\\GUI\\black_pawn.png");
        whitePawnIcon = new ImageIcon("src\\main\\java\\TheGame\\GUI\\white_pawn.png");

        // Calculate pawn dimensions and offsets
        pawnWidth = blackPawnIcon.getIconWidth();
        pawnHeight = blackPawnIcon.getIconHeight();
        xOffsetPawn = (70 - pawnWidth) / 2;
        yOffsetPawn = (70 - pawnHeight) / 2;

        // Set up the main window
        window = new JFrame("Chessboard with Pawns");
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setResizable(true);
        window.add(this);
        window.pack();
        window.setVisible(true);

        // Mouse listener for pawn dragging
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                currentMousePosition = e.getPoint();
                // Calculate board position from mouse coordinates
                int col = (e.getX() - (getWidth() - 560) / 2) / 70;
                int row = (e.getY() - (getHeight() - 560) / 2) / 70;

                // Check if a pawn is clicked
                if (col >= 0 && col < 8 && row >= 0 && row < 8 && board[row][col] != 0) {
                    draggedPawnX = col;
                    draggedPawnY = row;
                    isDragging = true;
                    draggedPawnValue = board[draggedPawnY][draggedPawnX];
                    initialPos = draggedPawnValue;

                    board[draggedPawnY][draggedPawnX] = 0; // Remove pawn from original position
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
                    // Calculate board position from mouse coordinates
                    int col = (e.getX() - (getWidth() - 560) / 2) / 70;
                    int row = (e.getY() - (getHeight() - 560) / 2) / 70;

                    // Check if the move is valid based on restrictions
                    // Black pawns
                    if (draggedPawnValue == -1) {
                        if (isValidMoveBlack(draggedPawnX, draggedPawnY, col, row)) {
                            // Checking if the new position if empty or not
                            if (board[row][col] == 0) {
                                board[row][col] = draggedPawnValue;
                            } else {
                                // If downward place the pawn back in its original position
                                if (col - draggedPawnX == 0) {
                                    board[draggedPawnY][draggedPawnX] = draggedPawnValue;
                                } else { // Else remove opponents pawn and place black pawn on that position
                                    board[row][col] = draggedPawnValue;
                                }
                            }
                        } else {
                            // If the move is not valid, place the pawn back in its original position
                            board[draggedPawnY][draggedPawnX] = draggedPawnValue;
                        }
                    } else if (draggedPawnValue == 1) { // White pawns
                        if (isValidMoveWhite(draggedPawnX, draggedPawnY, col, row)) {
                            // Checking if the new position if empty or not
                            if (board[row][col] == 0) {
                                board[row][col] = draggedPawnValue;
                            }
                            // If not empty, check if it's a diagonal move or upwards move
                            else {
                                // If upward place the pawn back in its original position
                                if (col - draggedPawnX == 0) {
                                    board[draggedPawnY][draggedPawnX] = draggedPawnValue;
                                } else { // Else remove opponents pawn and place white pawn on that position
                                    board[row][col] = draggedPawnValue;
                                }
                            }
                        } else {
                            // If the move is not valid, place the pawn back in its original position
                            board[draggedPawnY][draggedPawnX] = draggedPawnValue;
                        }
                    }

                    // Reset dragging variables
                    draggedPawnValue = 0;
                    draggedPawnImage = null;
                    isDragging = false;
                    repaint();
                }
            }

            // checking if it's valid for the black pawns
            private boolean isValidMoveBlack(int startX, int startY, int endX, int endY) {
                // Check if the move is within the board bounds
                if (endX < 0 || endX >= 8 || endY < 0 || endY >= 8) {
                    return false;
                }

                int deltaY = endY - startY;
                int deltaX = endX - startX;

                if (deltaX == -1 && deltaY == 1) {
                    // Diagonal down left
                    return true;
// <<<<<<< HEAD
                } else if (deltaX == 0 && deltaY == 1) {
                    // Down (Black)
                    return true;
                } else if (deltaX == 1 && deltaY == 1) {
                    // Diagonal down right
                    return true;
                }

// =======
//                  } else if (deltaX == 0 && deltaY == 1) {
//                     // Down (for black pawns)
//                      return true;
//                  }
//
// >>>>>>> Movement-Draft-Panos
                return false;
            }

            // checking if it's valid for the white pawns
            private boolean isValidMoveWhite(int startX, int startY, int endX, int endY) {
                // Check if the move is within the board bounds
                if (endX < 0 || endX >= 8 || endY < 0 || endY >= 8) {
                    return false;
                }

                int deltaY = endY - startY;
                int deltaX = endX - startX;

                if (deltaX == -1 && deltaY == -1) {
                    // Diagonal up left
                    return true;
                } else if (deltaX == 0 && deltaY == -1) {
                    // Up
                    return true;
                } else if (deltaX == 1 && deltaY == -1) {
                    // Diagonal up right
                    return true;
                }

                return false;

            }

        });

        // Mouse motion listener for updating pawn position during drag
        addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                currentMousePosition = e.getPoint();
                repaint();
            }
        });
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

        // draw the pawns on the board
        String currentPlayer = GameLoop.currentPlayer;
        if (currentPlayer == "Player 1") {
            for (int i = 0; i < board.length; i++) {
                for (int j = 0; j < board[i].length; j++) {
                    addPawnWhite(i, j, localGraphics2D, xOffset, yOffset);
                }
            }
        } else {
            for (int i = 0; i < board.length; i++) {
                for (int j = 0; j < board[i].length; j++) {
                    addPawnBlack(i, j, localGraphics2D, xOffset, yOffset);
                }
            }
        }

        // Draw the pawn being dragged
        if (isDragging && draggedPawnImage != null) {
            int x = currentMousePosition.x - pawnWidth / 2;
            int y = currentMousePosition.y - pawnHeight / 2;
            draggedPawnImage.paintIcon(this, g, x, y);
        }
    }

    // Update the board state and repaint
    public void setState(int[][] board) {
        this.board = board;
        repaint();
    }

    // Helper method to draw a pawn on the board
    public void addPawnBlack(int x, int y, Graphics2D localGraphics2D, int xOffset, int yOffset) {
        if (board[x][y] == -1) {
            blackPawnIcon.paintIcon(this, localGraphics2D, xOffset + y * 70 + xOffsetPawn,
                    yOffset + x * 70 + yOffsetPawn);
        }
    }

    public void addPawnWhite(int x, int y, Graphics2D localGraphics2D, int xOffset, int yOffset) {
        if (board[x][y] == 1) {
            whitePawnIcon.paintIcon(this, localGraphics2D, xOffset + y * 70 +
                    xOffsetPawn,
                    yOffset + x * 70 + yOffsetPawn);
        }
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

        MovementPawns ui = new MovementPawns(30, 30, 30);
        ui.setState(board);
    }
}
