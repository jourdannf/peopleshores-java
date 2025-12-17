package lotterysystem;

import java.util.Arrays;
import java.util.Scanner;

record User (String name, int bdayMonth, int bdayDay, int bdayYr) {};

public class LotterySystem {
    public static void main(String[] args) {
        User player = getUserInfo();

        while(ageIsWrong(player)) {
            player = getUserInfo();
        }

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

    public static boolean ageIsWrong(User player) {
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

}
