package TheGame.AIPlayer;

import java.util.*;

public class Evaluation {
    public static double eval(int[][] state){
        return 0;
    }

    public static List<int[][]> truncate(List<int[][]> importList){
        List<int[][]> returnList = new ArrayList<>();

        for (int i = 0; i < importList.size(); i++) {
            if (eval(importList.get(i)) > 0.5){
                returnList.add(importList.get(i));
            }
        }
        return returnList;
    }
}
