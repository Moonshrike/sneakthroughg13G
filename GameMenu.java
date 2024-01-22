package TheGame.AIPlayer;

import javax.swing.JFrame;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import TheGame.GameLoop.Loop;

public class GameMenu extends JFrame {
    public GameMenu() {
        setTitle("SNEAKTHROUGH");
        setSize(800, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel gameTitle = new JLabel("SNEAKTHROUGH");
        Font titleFont = new Font("Comic Sans MS", Font.BOLD, 60); 
        gameTitle.setFont(titleFont);
        gameTitle.setHorizontalAlignment(JLabel.CENTER);

        JPanel mainPanel = new JPanel(new GridBagLayout());

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));

        JButton buttonISMCTSVSRANDOM = new JButton("ISMCTSVSRANDOM");
        JButton buttonISMCTSAdvVSRANDOM = new JButton("ISMCTSAdvVSRANDOM");
        JButton buttonISMCTSVSISMCTSAdv = new JButton("ISMCTSVSISMCTSAdv");
        JButton buttonPlayerVSPlayer = new JButton("PlayerVSPlayer");
        JButton buttonPlayerVSAI = new JButton("PlayerVSAI");

        buttonPanel.add(buttonISMCTSVSRANDOM);
        buttonPanel.add(buttonISMCTSAdvVSRANDOM);
        buttonPanel.add(buttonISMCTSVSISMCTSAdv);
        buttonPanel.add(buttonPlayerVSPlayer);
        buttonPanel.add(buttonPlayerVSAI);

        mainPanel.add(buttonPanel);

        add(gameTitle, BorderLayout.NORTH);
        add(mainPanel);

        buttonISMCTSVSRANDOM.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Board gameBoard = new Board(State.totalBoard);
                dispose();

                SwingWorker<Void, Void> worker = new SwingWorker<Void, Void>() {
                    @Override
                    protected Void doInBackground() throws Exception {
                        // Your long-running task here
                        //Board gameBoard = new Board(State.totalBoard);
                        GameSimulation.simulateGameISMCTSVSRANDOM(gameBoard, 1000, Integer.MAX_VALUE, 0.4);
                        return null;
                    }
                };
                worker.execute();
            }
        });

        buttonISMCTSAdvVSRANDOM.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Board gameBoard = new Board(State.totalBoard);
                dispose();

                SwingWorker<Void, Void> worker = new SwingWorker<Void, Void>() {
                    @Override
                    protected Void doInBackground() throws Exception {
                        GameSimulation.simulateGameISMCTSAdvVSRANDOM(gameBoard, 1000, Integer.MAX_VALUE, 0.4);
                        return null;
                    }
                };
                worker.execute();           
            }
        });

        buttonISMCTSVSISMCTSAdv.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Board gameBoard = new Board(State.totalBoard);
                dispose();
                
                SwingWorker<Void, Void> worker = new SwingWorker<Void, Void>() {
                    @Override
                    protected Void doInBackground() throws Exception {
                        GameSimulation.simulateGameISMCTSVSISMCTSAdv(gameBoard, 1000, Integer.MAX_VALUE, 0.4);
                        return null;
                    }
                };
                worker.execute();
            }
            
        });

        buttonPlayerVSPlayer.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();

                SwingWorker<Void, Void> worker = new SwingWorker<Void, Void>() {
                    @Override
                    protected Void doInBackground() throws Exception {
                        Loop.main(null);
                        return null;
                    }
                };
                worker.execute();     
            }
        });

        buttonPlayerVSAI.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                JFrame twoButtonFrame = new JFrame("White Or Black");
                twoButtonFrame.setSize(800, 800); 
                twoButtonFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

                twoButtonFrame.setLayout(new FlowLayout());

                JLabel textLabel = new JLabel("Do you want to play as white or black?");
                twoButtonFrame.add(textLabel);

                JButton button1 = new JButton("White");
                JButton button2 = new JButton("Black");

                twoButtonFrame.add(button1);
                twoButtonFrame.add(button2);

                twoButtonFrame.setVisible(true);
            }
        });

    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new GameMenu().setVisible(true);
            }
        });
    }
}
