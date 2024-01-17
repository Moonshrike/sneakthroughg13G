package TheGame.AIPlayer;

public class Experiments {
    public static void main(String[] args) throws InterruptedException {
        EIter();
//        EDepth();
//        EUCT();
    }

    public static void EIter() throws InterruptedException {
        int wins = 0;
        for (int i = 0; i < 250; i+=25) {
            for (int j = 0; j < 200; j++) {
//                Board gameBoard = new Board(State.totalBoard);
                wins += GameSimulation.simulateGameISMCTSVSRANDOMWithoutGraphics(null, i, Integer.MAX_VALUE, 0.4);
            }
            System.out.print((double) wins/200 + " ");
            wins = 0;
        }
        System.out.println(" ");
        System.out.println(" ");

    }

    public static void EDepth() throws InterruptedException {
        Board gameBoard = new Board(State.totalBoard);
        int wins = 0;System.out.print((double) wins/20 + " ");
            wins = 0;

        for (int i = 0; i < 22; i+=1) {
            for (int j = 0; j < 200; j++) {
//                wins += GameSimulation.simulateGame(gameBoard, Integer.MAX_VALUE, i, 0.4);
            }
            System.out.print((double) wins/20 + " ");
            wins = 0;
        }
        System.out.println(" ");
        System.out.println(" ");

    }

    public static void EUCT() throws InterruptedException {
        Board gameBoard = new Board(State.totalBoard);
        int wins = 0;

        for (double i = 0; i < 2; i+=0.1) {
            for (int j = 0; j < 200; j++) {
//                wins += GameSimulation.simulateGame(gameBoard, 500, Integer.MAX_VALUE, i);
            }
            System.out.print((double) wins/20 + " ");
            wins = 0;
        }
        System.out.println(" ");
        System.out.println(" ");
    }
}
