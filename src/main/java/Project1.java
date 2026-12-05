
import java.util.ArrayList;
import java.util.Collections;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Project1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("X & O game \n Computer(X) You(O): ");
        String[][] gameBoard = new String[3][3];
        ArrayList<String> gifts = new ArrayList<>();
        gifts.add("Pen");
        gifts.add("Watch");
        gifts.add("Glasses");
        gifts.add("Teddy bear");
        gifts.add("Headphone");


        String exit = "y";
        while (exit.equalsIgnoreCase("y")) {


            initalaizeBoard(gameBoard);
            printBoard(gameBoard);

            while (true) {
                userPlay(gameBoard, sc);
                if (checkWinner(gameBoard, "O")) {
                    printBoard(gameBoard);
                    System.out.println("You Win!");
                    String gift = randomGift(gifts, sc);
                    System.out.println("Your gift is: " + gift + "!");
                    break;
                }
                if (isBoardFull(gameBoard)) {
                    printBoard(gameBoard);
                    System.out.println("Draw!");
                    break;
                }
                computerPlay(gameBoard);
                if (checkWinner(gameBoard, "X")) {
                    printBoard(gameBoard);
                    System.out.println("Computer Win!");
                    break;
                }
                if (isBoardFull(gameBoard)) {
                    printBoard(gameBoard);
                    System.out.println("Draw!");
                    break;
                }
                printBoard(gameBoard);

            }
            sc.nextLine();
            System.out.print("Are you want to play again? y for yes / any character to exit: ");
            exit = sc.nextLine();
        }

    }

    public static void computerPlay(String[][] gameBoard) {


        while (true) {
            int randomNum1 = (int) (Math.random() * 3);
            int randomNum2 = (int) (Math.random() * 3);
            if (gameBoard[randomNum1][randomNum2].equals("X") || gameBoard[randomNum1][randomNum2].equals("O")) {
                continue;
            }
            gameBoard[randomNum1][randomNum2] = "X";
            break;
        }
    }


    public static void printBoard(String[][] gameBoard) {
        for (int i = 0; i < gameBoard.length; i++) {
            for (int j = 0; j < gameBoard[i].length; j++) {
                System.out.print(gameBoard[i][j] + " | ");
            }
            System.out.println("");

        }
        System.out.println("------------------------\n");
    }

    public static void initalaizeBoard(String[][] gameBoard) {
        for (int i = 0; i < gameBoard.length; i++) {
            for (int j = 0; j < gameBoard[i].length; j++) {
                int num = i * 3 + j + 1;
                gameBoard[i][j] = String.valueOf(num);
            }


        }
    }


    public static void userPlay(String[][] gameBoard, Scanner sc) {
        while (true) {
            System.out.println("Please enter a number 1-9: ");
            int number;

            try {
                number = sc.nextInt();
            }catch (InputMismatchException e){
                System.out.println("Invalid input! Please enter a number.");
                sc.nextLine();
                continue;
            }

            if (number > 9 || number < 1) {
                System.out.println("Invalid place");
                continue;
            }
            int i = (number - 1) / 3;
            int j = (number - 1) % 3;
            if (gameBoard[i][j].equals("X") || gameBoard[i][j].equals("O")) {
                System.out.println("place already taken!");
                continue;
            }
            gameBoard[i][j] = "O";
            break;
        }


    }

    public static boolean checkWinner(String[][] gameBoard, String symbol) {
        for (int i = 0; i < 3; i++) {
            if (gameBoard[i][0].equals(gameBoard[i][1]) &&
                    gameBoard[i][1].equals(gameBoard[i][2]) &&
                    gameBoard[i][0].equals(symbol)) {
                return true;
            }
        }
        for (int j = 0; j < 3; j++) {
            if (gameBoard[0][j].equals(gameBoard[1][j]) &&
                    gameBoard[1][j].equals(gameBoard[2][j]) &&
                    gameBoard[0][j].equals(symbol)) {
                return true;
            }

        }

        if (gameBoard[0][0].equals(gameBoard[1][1]) &&
                gameBoard[1][1].equals(gameBoard[2][2]) && gameBoard[0][0].equals(symbol)) {
            return true;
        }
        if (gameBoard[0][2].equals(gameBoard[1][1]) &&
                gameBoard[1][1].equals(gameBoard[2][0]) && gameBoard[0][2].equals(symbol)) {
            return true;
        }


        return false;
    }


    public static boolean isBoardFull(String[][] gameBoard) {

        for (String[] arr : gameBoard) {
            for (String element : arr) {
                if (Character.isDigit(element.charAt(0))) {
                    return false;
                }
            }
        }
        return true;
    }

    public static String randomGift(ArrayList<String> gifts, Scanner sc) {
        Collections.shuffle(gifts);



        while (true) {
            System.out.println("Enter a number 1-" + gifts.size() + " as you want to collect the gift: ");
            try {
                int num = sc.nextInt();

                if (num >= 1 && num <= gifts.size()) {
                    return gifts.get(num - 1);
                }

                System.out.println("Pls enter number 1-" + gifts.size() + ": ");


            } catch (InputMismatchException e) {
                System.out.println("Wrong input! pls enter a integer 1-" + gifts.size());
                sc.nextLine();
            }


        }


    }
}



