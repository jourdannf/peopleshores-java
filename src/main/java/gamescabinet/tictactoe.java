package gamescabinet;

import java.util.Random;

public class tictactoe {
    char[][] boardGame = new char[3][3];
    int[][] availableSpaces = {{0,0}, {0,1}, {0,2}, {1,0}, {1,1}, {1,2}, {2,0}, {2,1}, {2,2}};

    Random random = new Random();
    boolean isUserPlaying = random.nextBoolean();

    char CPU_MARK = 'X';

    if (isUserPlaying) {
        //user chooses place
        //character is placed in boardGame array
        //place is removed from availableSpaces



    }else {
        //computer making choice
        //choose randomly their position from list of available places
        //remove their position from availableSpaces

        int randIdx = random.nextInt(availableSpaces.length);
        int[] cpuChoice = availableSpaces[randIdx];

        boardGame[cpuChoice[0]][cpuChoice[1]] = CPU_MARK;

    }
}
