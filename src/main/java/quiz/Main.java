package quiz;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Welcome to Test Maker 3000");
        System.out.println("There's currently no quizzes in our system. Create your first quiz to begin.");
        System.out.println("What will be the title of your quiz?");

        String title = input.nextLine();

        System.out.println("How many questions did you want to create for your quiz?");
        int questionAmt = 0;

        do {

            try {
                questionAmt = Integer.parseInt(input.nextLine());

                if (questionAmt <= 0) {
                    System.out.println("Invalid input. Please provide a positive number greater than zero.");
                }
            }catch (NumberFormatException e){
                System.out.println("Invalid input. Please provide a number in numerical format.");
            }

        }while(questionAmt <= 0);

        for (int i = 0; i < questionAmt; ++i) {
            System.out.println("What type of question did you want to create for Question " + i + "?");
            System.out.println("true/false, multiple choice");
        }

    }
}
