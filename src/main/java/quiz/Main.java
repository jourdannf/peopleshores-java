package quiz;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        List<Quiz> quizzes = new ArrayList<>();

        System.out.println("Welcome to Test Maker 3000");


        boolean keepAsking = true;

        while (keepAsking) {
//            printMenu();

            int opt = -1;

            try {
                opt = Integer.parseInt(input.nextLine());
            }catch (NumberFormatException e){
                System.err.println(e.getMessage());
            }

            switch (opt){
                case 1:
                    try {
                        Quiz newQuiz = createAQuiz();
                        quizzes.add(newQuiz);
                    }catch (NumberFormatException e) {
                        System.err.println("Invalid input. Please enter a numerical value");
                    }catch (MenuChoiceException e) {
                        System.err.println(e.getMessage());
                    }

                    break;
                case 2:
                    takeAQuiz();
                    break;
                case 3:
                    printTestResults();
                    break;
            }
        }


        //Create a Quiz
        //Take a Quiz
        //  Register a User
        //  Login as a user
        //  Must be logged in to take a test
        //Print Test Results
        //  Must be logged in to check test results

//        String[] questionTypes = {"true/false", "multiple choice"};
//
//        //for each question, you need to get the type, prompt, choices, and correct answers
//
//        List<Question> questions = new ArrayList<Question>();
//
//        for (int i = 0; i < questionAmt; ++i) {
//            System.out.println("For question " + i + ", what question did you want to ask?");
//            String prompt = input.nextLine();
//
//            System.out.println("What type of question did you want to create?");
//            printQuestionTypes();
//
//            int choice = 0;
//
//            do {
//                try {
//                    choice = Integer.parseInt(input.nextLine());
//                }catch (NumberFormatException e) {
//                    System.out.println("Invalid input. Please provide your choice based on the number available in the prompt");
//                }
//            }while (choice > 2 || choice <= 0);
//
//
//
//
//            switch (choice) {
//                case 1:
//                    System.out.println("What's the answer to this question? ");
//                    String answer = input.nextLine();
//                    questions.add(new Question("true/false", prompt, Arrays.asList("true", "false"), Arrays.asList(answer)));
//                    break;
//
//                case 2:
//                    System.out.println("Choose an answer style (1=multiple answers, 2=single answer): ");
//
//                    try {
//                        int opt = Integer.parseInt(input.nextLine());
//                        do {
//                            try {
//                                choice = Integer.parseInt(input.nextLine());
//                            }catch (NumberFormatException e) {
//                                System.out.println("Invalid input. Please provide your choice based on the number available in the prompt");
//                            }
//                        }while (choice > 2 || choice <= 0);
//                    }
//
//                    break;
//            }
//
//        }



    }

    private static Quiz createAQuiz () {
        System.out.println("What will be the title of your quiz?");

        String title = input.nextLine();

        System.out.println("How many questions did you want to create for your quiz?");
        int questionAmt = 0;

        do {

            questionAmt = Integer.parseInt(input.nextLine());

            if (questionAmt <= 0) {
                System.err.println("Invalid input. Please provide a positive number greater than zero.");
            }

        }while(questionAmt > 0);


        return null;
    }

    private static void takeAQuiz() {

    }

    private static void printTestResults() {

    }

    private static void printQuestionTypes () {

    }
}
