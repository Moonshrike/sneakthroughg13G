package TheGame.GameLoop;

import TheGame.GUI.GUI;

/**
 * The loop class controls the flow of the game.
 */
public class Loop {
    public static int iter = 1; // determines whose turn it is

    public static void main(String[] args) {
        State state = new State();
        gameLoop(state);
    }

    /**
     * allows the 1st player to make a move
     * 
     * @param state state of three boards
     * @param ui    shows the board
     */
    public static void player1Turn(State state, GUI ui) {
        // System.out.println(Arrays.deepToString(state.getP1Board()));

        while (true) {
            ui.setState(state.getBoard());

            if (ui.stoppingCondition) {
                ui.stoppingCondition = false;
                break;
            }
        }
    }

    /**
     * allows the 1st player to make a move
     * 
     * @param state state of three boards
     * @param ui    shows the board
     */
    public static void player2Turn(State state, GUI ui) {
        // System.out.println(Arrays.deepToString(state.getP2Board()));

        while (true) {
            ui.setState(state.getBoard());
            if (ui.stoppingCondition) {
                ui.stoppingCondition = false;
                break;
            }
        }
    }

    /**
     * Controls the flow of the game
     * 
     * @param state provides state of three boards to players
     */
    public static void gameLoop(State state) {
        GUI ui = new GUI(30, 30, 30);
        while (true) {
            player1Turn(state, ui);
            iter++;
            player2Turn(state, ui);
            iter++;

            // ui.showTUIBoard();
        }

    }
}
