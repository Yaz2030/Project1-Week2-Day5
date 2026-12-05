import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Project1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("X & O game: ");

        String[][] gameBoard = new String[3][3];
        initalaizeBoard(gameBoard);

        printBoard(gameBoard);
        computerPlay(gameBoard);
        printBoard(gameBoard);


    }

    public static void computerPlay(String[][] gameBoard) {
        int randomNum1 = (int) (Math.random() * 3);
        int randomNum2 = (int) (Math.random() * 3);
        gameBoard[randomNum1][randomNum2] = "X";
    }


    public static void printBoard(String[][] gameBoard) {
        for (int i = 0; i < gameBoard.length; i++) {
            for (int j = 0; j < gameBoard.length; j++) {
                System.out.print(gameBoard[i][j] + " | ");
            }
            System.out.println("");

        }
        System.out.println("------------------------\n");
    }

    public static void initalaizeBoard(String[][] gameBoard){
        for (int i = 0; i < gameBoard.length; i++) {
            for (int j = 0; j < gameBoard[i].length; j++) {
                int num = i * 3 + j + 1;
               gameBoard[i][j] = "" + num;
            }


        }
    }


}



