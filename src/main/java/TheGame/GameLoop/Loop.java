package TheGame.GameLoop;

import TheGame.GUI.GUI;
import TheGame.SNBoard.ChessBoard;

import java.util.Arrays;
import java.util.Scanner;

public class Loop {
    public static int iter = 1;

    public static void main(String[] args) {
        State state = new State();
        gameLoop(state);
    }

    public static void player1Turn(State state, GUI ui){
//        System.out.println(Arrays.deepToString(state.getP1Board()));

        while (true){
            ui.setState(state.getP1Board());

            if (ui.stoppingCondition){
                ui.stoppingCondition = false;
                break;
            }
        }
    }
    public static void player2Turn(State state, GUI ui){
//        System.out.println(Arrays.deepToString(state.getP2Board()));

        while (true){
            ui.setState(state.getP2Board());
            if (ui.stoppingCondition){
                ui.stoppingCondition =false;
                break;
            }
        }
    }


    public static void gameLoop(State state) {
        GUI ui = new GUI(30, 30, 30);
        while (true){
            player1Turn(state, ui);
            iter++;
            player2Turn(state, ui);
            iter++;

//            ui.showTUIBoard();
        }


    }
}
