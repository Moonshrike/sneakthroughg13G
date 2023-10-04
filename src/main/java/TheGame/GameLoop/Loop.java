package TheGame.GameLoop;

import TheGame.GUI.GUI;
import TheGame.SNBoard.ChessBoard;

import java.util.Scanner;

public class Loop {


    public static void main(String[] args) {
        State state = new State();
        gameLoop(state);
    }

    public static void gameLoop(State state) {
        GUI ui = new GUI(30, 30, 30);

        int iter = 0;

        while (true){
            if (iter%2 == 0) {
                ui.setState(state.getP1Board());

            } else {
                ui.setState(state.getP2Board());
            }
            iter++;
        }
    }
}
