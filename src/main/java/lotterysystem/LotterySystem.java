package lotterysystem;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

record User (String name, int bdayMonth, int bdayDay, int bdayYr) {};

public class LotterySystem {
    public static void main(String[] args) {
        User player = getUserInfo();

        while(ageIsWrong(player)) {
            player = getUserInfo();
        }

        Integer[] ticket = new Integer[6];

        System.out.println("It's time to start the lottery! \nDid you want to use a lucky dip to pick your numbers? (y/n)");

        Scanner input = new Scanner(System.in);
        String doLuckyDip = input.nextLine();

        while (!(doLuckyDip.equalsIgnoreCase("y") || doLuckyDip.equalsIgnoreCase("n"))) {
            System.out.println("Invalid input. Please enter a \"y\" for yes or \"n\" for no. ");
            doLuckyDip = input.nextLine();
        }

        if (doLuckyDip.equalsIgnoreCase("y")) {
            ticket = generateComputerNumbers();
        }else if (doLuckyDip.equalsIgnoreCase("n")){
            System.out.println("Pick six lottery numbers that range from 1-49");

            ticket = getNumbers();
        }

        System.out.println("Ok, so your lottery numbers are " + Arrays.toString(lottery));
        System.out.println("Are your ready to run the lottery? (y/n)");
        String ready = input.nextLine();

        while (!(ready.equalsIgnoreCase("y") || ready.equalsIgnoreCase("n"))){
            System.out.println("Invalid input. Please enter a \"y\" for yes or \"n\" for no. ");
            ready = input.nextLine();
        }

        System.out.println("Calculating...");

        Integer[] lottery = generateComputerNumbers();

        System.out.println("The winning lottery numbers are: " + Arrays.toString(lottery));

        int correctAns = 0;
        for (int i = 0; i < 6; i ++) {
            if (lottery[i].equals(ticket[i])) {
                ++correctAns;
            }
        }

        System.out.println("Did you want to see how much you won? (y/n");


    }

    static User getUserInfo() {
        boolean monthCheck = true;
        Scanner input = new Scanner(System.in);

        System.out.println("Please provide your name: ");
        String name = input.nextLine();


        System.out.println("Please enter your birth month in numerical format (MM): ");
        int month = input.nextInt();

        while (month > 12 || month < 1) {
            System.out.println("Invalid input. Please enter your birth month in numerical format (MM): ");
            month = input.nextInt();
        }

        System.out.println("Please enter your birth day in numerical format (DD): ");

        int day = input.nextInt();

        if (Arrays.asList(1,3,5,7,8,10,12).contains(month)) {
            while (day < 1 || day > 31) {
                System.out.println("Invalid input. Please enter your birth day in numerical format (DD): ");
                day = input.nextInt();
            }
        }else if (Arrays.asList(4,6,9,11).contains(month)) {
            while (day < 1 || day > 30) {
                System.out.println("Invalid input. Please enter your birth day in numerical format (DD): ");
                day = input.nextInt();
            }
        }else {
            while(day < 1 || day > 29) {
                System.out.println("Invalid input. Please enter your birth day in numerical format (DD): ");
                day = input.nextInt();
            }
        }

        System.out.println("Please enter your birth year in numerical format (YYYY): ");
        int year = input.nextInt();

        while (year < 1924 || year > 2024) {
            System.out.println("Invalid input. Please enter your birth year in numerical format (YYYY): ");
            year = input.nextInt();
        }

        return new User(name, month, day, year);
    }

    static boolean ageIsWrong(User player) {
        boolean ageCheck = false;

        while (!ageCheck) {
            int potentialAge = 2024 - player.bdayYr();

            if (potentialAge < 18 || potentialAge > 100) {
                System.out.println("You do not meet the age requirements for this game. Please try again.");
                return true;
            }else if (potentialAge == 18) {
                if (player.bdayMonth() == 6 && player.bdayDay() > 10) {
                    System.out.println("You do not meet the age requirements for this game. Please try again.");
                    return true;
                }else if (player.bdayMonth() > 6) {
                    System.out.println("You do not meet the age requirements for this game. Please try again.");
                    return true;
                }else {
                    ageCheck = true;
                }
            }else {
                ageCheck = true;
            }
        }

        return false;
    }

    public static Integer[] getNumbers() {
        Integer[] numbers = new Integer[6];
        Scanner input = new Scanner(System.in);

        for (int index = 0; index < 6; ++index) {
            System.out.println("Choose your number for slot " + (index + 1) + ": " );
            int choice = input.nextInt();

            boolean invalidInput = true;

            while (invalidInput) {
                if (choice < 1 || choice > 49) {
                    System.out.println("Invalid input. Please pick a number in between 1-49.");
                    choice = input.nextInt();
                }else if (Arrays.asList(numbers).contains(choice)) {
                    System.out.println("Invalid input. Please pick a number you haven't chosen already.");
                    choice = input.nextInt();
                }else {
                    invalidInput = false;
                }
            }

            numbers[index] = choice;
        }



        return numbers;

    }

    public static Integer[] generateComputerNumbers (){
        Integer[] numbers = new Integer[6];
        Random random = new Random();

        for (int i = 0; i < 6; ++i) {
            int pick = random.nextInt(49) + 1;
            while (Arrays.asList(numbers).contains(pick)) {
                pick = random.nextInt(49) + 1;
            }
            numbers[i] = pick;
        }

        return numbers;
    }

    public static String binaryQuestionValidation (String question) {
        System.out.println(question);
        Scanner input = new Scanner(System.in);

        String response = input.nextLine();
        while (!(response.equalsIgnoreCase("y") || response.equalsIgnoreCase("n"))){
            System.out.println("Invalid input. Please enter a \"y\" for yes or \"n\" for no. ");
            response = input.nextLine();
        }

        return response;
    }

}
