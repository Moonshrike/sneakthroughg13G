package TheGame.GameLoop;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

import TheGame.GUI.GUI;

import java.awt.*;


public class menu extends JFrame {
    private JButton playerVsPlayerButton;
    private JButton playerVsAIButton;

    String player1;
    String player2;
    
    
    public menu() {
        setTitle("sneakthrough - Game Main Menu");
        setSize(400, 400);
        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); 


        JLabel gameTitle = new JLabel("sneakthrough");
        Font titleFont = new Font("Comic Sans MS", Font.BOLD, 40); 
        gameTitle.setFont(titleFont);
        gameTitle.setHorizontalAlignment(JLabel.CENTER);

        playerVsPlayerButton = new JButton("Player vs Player");
        playerVsAIButton = new JButton("Player vs AI");

       
        playerVsPlayerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
// <<<<<<< HEAD
                openPlayerVsPlayerScreen();
// =======
                // openGameScreen("player 1", "super robot");
// >>>>>>> origin/EndGameScreen
            }
        });

        playerVsAIButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                openGameScreen("player 1", "super robot");
            }
        });

        
        JPanel MenuPanel = new JPanel(new BorderLayout());

     
        MenuPanel.add(gameTitle, BorderLayout.NORTH);

        
        JPanel buttonPanel = new JPanel(new GridLayout(2, 1));
        buttonPanel.add(playerVsPlayerButton);
        buttonPanel.add(playerVsAIButton);
        buttonPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        
        MenuPanel.add(buttonPanel, BorderLayout.CENTER);

        add(MenuPanel);
    }
    

// <<<<<<< HEAD
    private void openPlayerVsPlayerScreen() {
        JFrame playerVsPlayerFrame = new JFrame("Player vs Player");
        playerVsPlayerFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    
        // Increase the size and set it to be centered
        playerVsPlayerFrame.setSize(600, 300);
        playerVsPlayerFrame.setLocationRelativeTo(this);
    
        JTextField player1NameField = new JTextField("Player 1");
        JTextField player2NameField = new JTextField("Player 2");
        JButton playButton = new JButton("Play");
    
        playButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                
                openGameScreen(player1NameField.getText(), player2NameField.getText());
                playerVsPlayerFrame.dispose();
            }
        });
    
        JPanel playerVsPlayerPanel = new JPanel(new GridBagLayout());
        GridBagConstraints GBconst = new GridBagConstraints();
        GBconst.insets = new Insets(10, 10, 10, 10); 
        GBconst.gridx = 0;
        GBconst.gridy = 0;
        playerVsPlayerPanel.add(new JLabel("Player 1 Name:"), GBconst);
    
        GBconst.gridx = 1;
        playerVsPlayerPanel.add(player1NameField, GBconst);
    
        GBconst.gridx = 0;
        GBconst.gridy = 1;
        playerVsPlayerPanel.add(new JLabel("Player 2 Name:"), GBconst);
    
        GBconst.gridx = 1;
        playerVsPlayerPanel.add(player2NameField, GBconst);
    
        GBconst.gridx = 0;
        GBconst.gridy = 2;
        GBconst.gridwidth = 2; 
        playerVsPlayerPanel.add(playButton, GBconst);
    
        playerVsPlayerFrame.add(playerVsPlayerPanel);
        playerVsPlayerFrame.setVisible(true);
    }
    
    

//     private void openGameScreen(String player1Name, String player2Name) {
//
// =======
    
   

    private void openGameScreen(String player1Name, String player2Name) {

        player1 = player1Name; // Store player names
        player2 = player2Name;
// >>>>>>> origin/EndGameScreen
          State state = new State();
    

    Thread gameThread = new Thread(() -> {
        Loop.gameLoop(state);
    });
    gameThread.start();

    
        }
// <<<<<<< HEAD
// =======
//
//
// >>>>>>> origin/EndGameScreen
    
    
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new menu().setVisible(true);
            }
        });
    }
}
