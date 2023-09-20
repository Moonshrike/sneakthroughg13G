package TheGame.GUI;

// **************************************************************************
// CORRECT BOARD + MOUSE CHOOSE
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class CircleMoverApp extends JFrame {


//SET CIRCLE COORDINATES
    private int redCircleX = 1;
    private int redCircleY = 1;
    private int blueCircleX = 1;
    private int blueCircleY = 8;
    private int newBlueCircleX = 2; 
    private int newBlueCircleY = 8; 

    private final int cellSize = 50;

    private JTextField xTextField;
    private JTextField yTextField;
    private JRadioButton redRadioButton;
    private JRadioButton blueRadioButton;
    private JRadioButton newBlueRadioButton; 
    private ButtonGroup circleGroup;


//ROWS AND COLUMNS
    private final String[] rows = {"1", "2", "3", "4", "5", "6", "7", "8", "9"};
    private final String[] columns = {"1", "2", "3", "4", "5", "6", "7", "8", "9"};


    private boolean isRedCircleSelected = true;

    public CircleMoverApp() {
        setTitle("Circle Mover App");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        xTextField = new JTextField(5);
        yTextField = new JTextField(5);


        JButton moveButton = new JButton("Move");
        JPanel controlPanel = new JPanel();


    //COORDINATES BUTTONS
        controlPanel.add(new JLabel("X:"));
        controlPanel.add(xTextField);
        controlPanel.add(new JLabel("Y:"));
        controlPanel.add(yTextField);
        controlPanel.add(moveButton);


        redRadioButton = new JRadioButton("Red Circle");
        blueRadioButton = new JRadioButton("Blue Circle");
        newBlueRadioButton = new JRadioButton("New Blue Circle"); 


        circleGroup = new ButtonGroup();
        circleGroup.add(redRadioButton);
        circleGroup.add(blueRadioButton);
        circleGroup.add(newBlueRadioButton); 

        JPanel radioPanel = new JPanel();
        //radioPanel.add(redRadioButton);
        //radioPanel.add(blueRadioButton);
        //radioPanel.add(newBlueRadioButton); 

        redRadioButton.setSelected(true);


//MOUSE FEATURE - MOVE
        moveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int newX = Integer.parseInt(xTextField.getText());
                    int newY = Integer.parseInt(yTextField.getText());

                    if (isValidCoordinate(newX) && isValidCoordinate(newY)) {
                        if (isRedCircleSelected) {
                            redCircleX = newX;
                            redCircleY = newY;
                        } else if (blueRadioButton.isSelected()) {
                            blueCircleX = newX;
                            blueCircleY = newY;
                        } else if (newBlueRadioButton.isSelected()) {
                            newBlueCircleX = newX;
                            newBlueCircleY = newY;
                        }
                        repaint();
                    } else {
                        JOptionPane.showMessageDialog(CircleMoverApp.this, "Invalid coordinates."); //RESTRICTION 1
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(CircleMoverApp.this, "Invalid input. Please enter integers."); //RESTRICTION 2
                }
            }
        });

        JPanel boardPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                drawGrid(g);
                drawCircle(g);
            }
        };
        boardPanel.setPreferredSize(new Dimension(9 * cellSize, 9 * cellSize));

        boardPanel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int x = e.getX() / cellSize;
                int y = e.getY() / cellSize;

                if (x == redCircleX && y == redCircleY) {
                    isRedCircleSelected = true;
                    redRadioButton.setSelected(true);
                } else if (x == blueCircleX && y == blueCircleY) {
                    isRedCircleSelected = false;
                    blueRadioButton.setSelected(true);
                } else if (x == newBlueCircleX && y == newBlueCircleY) {
                    isRedCircleSelected = false;
                    newBlueRadioButton.setSelected(true); 
                }

                repaint();
            }
        });

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(20, 20, 20, 20);
        setLayout(new GridBagLayout());
        add(controlPanel, gbc);
        gbc.gridy = 1;
        add(radioPanel, gbc);
        gbc.gridy = 2;
        add(boardPanel, gbc);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private boolean isValidCoordinate(int coord) {
        return coord >= 0 && coord <= 8;
    }

//BOARD
    private void drawGrid(Graphics g) {
        g.setColor(Color.BLACK);

        Font labelFont = new Font("Arial", Font.PLAIN, 18);
        g.setFont(labelFont);

        for (int i = 0; i < rows.length; i++) {
            g.drawString(rows[i], cellSize / 4, (i + 2) * cellSize - cellSize / 4);
        }

        for (int i = 0; i < columns.length; i++) {
            g.drawString(columns[i], (i + 1) * cellSize - cellSize / 4 + cellSize / 2, cellSize / 2);
        }

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                g.drawRect(i * cellSize, j * cellSize, cellSize, cellSize);
            }
        }
    }

//CIRCLES
    private void drawCircle(Graphics g) {
        g.setColor(Color.RED);
        g.fillOval(redCircleX * cellSize, redCircleY * cellSize, cellSize, cellSize);

        g.setColor(Color.BLUE);
        g.fillOval(blueCircleX * cellSize, blueCircleY * cellSize, cellSize, cellSize);
        
        // Draw the new blue circle
        g.fillOval(newBlueCircleX * cellSize, newBlueCircleY * cellSize, cellSize, cellSize);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new CircleMoverApp();
        });
    }
}


/* 
UPDATES
------

1)RESTRICTIONS TO THE MOVES --> 1 STEP ONLY UP

2)HIDE OPPOSITE MOVES

3)WIN SYSTEM

4)REMOVE THE SPAWNS OPPONENTS

5)INTRODUCTION PAGE
*/

