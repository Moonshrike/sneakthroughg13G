package TheGame.GameLoop;

import TheGame.GUI.GUI;
import TheGame.SNBoard.ChessBoard;

import java.util.Scanner;

public class Loop {


    public static void main(String[] args) {
        State state = new State();
        gameLoop(state);
    }

    public static void player1Turn(State state, GUI ui){
        while (true){
            ui.setState(state.getP1Board());
            if (ui.stoppingCondition){
                ui.stoppingCondition =false;
                break;
            }
        }
    }
    public static void player2Turn(State state, GUI ui){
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

            player2Turn(state, ui);
        }

//        GUI ui = new GUI(30, 30, 30);
//
//        int iter = 0;
//
//        while (true){
//            if (iter%2 == 0) {
//                ui.setState(state.getP1Board());
//                while(!state.isStateChanged()){
//
//                }
//                state.setP1Board(ui.getBoard());
//
//            } else {
//                ui.setState(state.getP2Board());
//                while(!state.isStateChanged()){
//
//                }
//                state.setP2Board(ui.getBoard());
//            }
//            iter++;
//        }
    }
}
