package lotterysystem;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

record User (String name, int bdayMonth, int bdayDay, int bdayYr) {};

public class LotterySystem {
    public static void main(String[] args) {
        boolean runGame = true;

        while (runGame) {
            User player = getUserInfo();

            while (ageIsWrong(player)) {
                player = getUserInfo();
            }

            int numbersDrawn = 6;
            Integer[] ticket = new Integer[numbersDrawn];
            Integer[] lottery = new Integer[numbersDrawn];
            int correctAns = 0;
            boolean keepPlaying = true;
            boolean generatedNumbers = false;
            boolean lotteryDrawn = false;
            int min = 0;
            int max = 0;
            int[] winningAmount = {1,2,4,8};
            Integer ticketBonusBall = null;
            Integer lotteryBonusBall = null;
            boolean bonusBall = false;
            boolean wonBonusBall = false;

            System.out.println("It's time to start the lottery!");

            while (keepPlaying) {
                printMenu();

                Scanner input = new Scanner(System.in);
                int menuOpt = input.nextInt();

                if (menuOpt == 1) {
                    if (!generatedNumbers) {
                        System.out.println("Our lottery system allows for users to pick the range of numbers they want to pick from.");
                        System.out.println("Please pick a minimum you want to start your range at: ");
                        min = input.nextInt();

                        System.out.println("Please pick a maximum you want to end your range at: ");
                        max = input.nextInt();

                        while (max - min < numbersDrawn || min > max) {
                            System.out.println("The range between the minimum and maximum must be at least "+ numbersDrawn +" and the minimum must be less than the maximum. Please try again.");
                            System.out.println("Please pick a minimum you want to start your range at: ");
                            min = input.nextInt();

                            System.out.println("Please pick a maximum you want to end your range at: ");
                            max = input.nextInt();
                        }

                        bonusBall = askForBonusBall();

                        System.out.println("Pick " + numbersDrawn + "lottery numbers that range from " + min + "-" + max);
                        ticket = getNumbers(min, max, numbersDrawn);
                        ticketBonusBall = getBonusBall(min, max, "user");
                        generatedNumbers = true;

                        System.out.println("Ok, so your lottery numbers are " + Arrays.toString(ticket));
                    }else {
                        System.out.println("You've already picked your numbers for this lottery draw.");
                    }
                } else if (menuOpt == 2) {
                    if (!generatedNumbers) {
                        System.out.println("Our lottery system allows for users to pick the range of numbers they want to pick from.");
                        System.out.println("Please pick a minimum you want to start your range at: ");
                        min = input.nextInt();

                        System.out.println("Please pick a maximum you want to end your range at: ");
                        max = input.nextInt();

                        bonusBall = askForBonusBall();

                        ticket = generateComputerNumbers(min, max, numbersDrawn, bonusBall);

                        ticketBonusBall = bonusBall ? getBonusBall(min, max, "computer") : null;

                        System.out.println("Ok, so your lottery numbers are " + Arrays.toString(ticket) +
                                (bonusBall ? "\nAnd your bonus ball is " + ticketBonusBall : ""));
                        generatedNumbers = true;
                    }else {
                        System.out.println("You've already picked your numbers for this lottery draw.");
                    }
                } else if (menuOpt == 3) {
                    if (!lotteryDrawn && generatedNumbers) {
                        System.out.println("Calculating...");

                        lottery = generateComputerNumbers(min, max, numbersDrawn, bonusBall);

                        lotteryBonusBall = bonusBall ? getBonusBall(min, max, "computer") : null;

                        System.out.println("The winning lottery numbers are: " + Arrays.toString(lottery) +
                                (bonusBall ? "\nAnd your bonus ball is " + lotteryBonusBall : ""));

                        for (int i = 0; i < numbersDrawn; i++) {
                            if (Arrays.asList(lottery).contains(ticket[i])) {
                                correctAns += 1;
                            }
                        }

                        if (lotteryBonusBall != null){
                            wonBonusBall = lotteryBonusBall.equals(ticketBonusBall) || Arrays.asList(lottery).contains(ticketBonusBall);
                        }

                        lotteryDrawn = true;
                    }else if (!generatedNumbers) {
                        System.out.println("You haven't drawn your numbers yet. Please pick your lottery tickets first.");
                    }else {
                        System.out.println("The lottery has already been run.");

                    }
                } else if (menuOpt == 4) {

                    if (generatedNumbers && lotteryDrawn) {
                        System.out.println("Your lottery ticket numbers are: " + Arrays.toString(ticket) +
                                (bonusBall ? "\nAnd your bonus ball is " + ticketBonusBall : ""));
                        System.out.println("The winning lottery numbers are: " + Arrays.toString(lottery) +
                                (bonusBall ? "\nAnd your bonus ball is " + lotteryBonusBall : ""));

                        //bonus ball: if you get 5 or more correct + a bonus ball, there's a separate prize

                        if (correctAns == numbersDrawn) {
                            System.out.println("Congrats! You won jackpot!");
                        } else if (correctAns >= 5) {
                            System.out.println("Congrats! You won £"+ (winningAmount[3] + (wonBonusBall ? 50 : 0)) +".");
                        } else if (correctAns == 4) {
                            System.out.println("Congrats! You won £"+ winningAmount[2] +".");
                        } else if (correctAns == 3) {
                            System.out.println("Congrats! You won £"+ winningAmount[1] +".");
                        } else if (correctAns == 2) {
                            System.out.println("Congrats! You won £"+ winningAmount[0] +".");
                        } else {
                            System.out.println("Sorry :( You didn't win anything.");
                        }

                        keepPlaying = false;
                    }else {
                        System.out.println("You haven't drawn your numbers or run the lottery. Please do that first before you check if you've won.");
                    }
                } else if (menuOpt == 5) {
                    if (lotteryDrawn) {
                        System.out.println("The lottery has already been drawn. You cannot change the payout amounts after the lottery has been drawn.");
                    }else {
                        System.out.println("Decide how much you want to win based on how many lottery numbers you get correct.");

                        for (int i = 0; i < 4; ++i) {
                            System.out.println("How much did you want to win if you get " + (i + 2) + " numbers right?");

                            winningAmount[i] = input.nextInt();

                            while (i != 0 && winningAmount[i] < winningAmount[i-1]) {
                                System.out.println("The amount you want to win if you get " + (i+2) + "correct must be greater than" +
                                        " the amount you receive if you get " + (i+1) + " correct. Please try again.");
                                winningAmount[i] = input.nextInt();
                            }
                        }
                    }
                }else if (menuOpt == 6) {

                    if (!generatedNumbers && !lotteryDrawn) {
                        System.out.println("How many numbers did you want to be drawn on the ticket.");
                        numbersDrawn = input.nextInt();

                        while (numbersDrawn < 5) {
                            System.out.println("The amount of numbers that can be drawn can't be less than five. Please try again.");
                            numbersDrawn = input.nextInt();
                        }
                    }else {
                        System.out.println("You've already drawn your numbers."+
                                "\nYou cannot change the amount drawn after you've drawn your numbers. Choose another menu option.");
                    }

                }else {
                    System.out.println("Invalid input. Please enter a valid number from the menu option. ");
                }
            }
            System.out.println("Did you want to restart the game again? (y/n)");

            Scanner input = new Scanner(System.in);
            String response = input.nextLine();

            while (!(response.equalsIgnoreCase("y") || response.equalsIgnoreCase("n"))) {
                System.out.println("Invalid input. Please enter a \"y\" for yes or \"n\" for no. ");
                response = input.nextLine();
            }

            if (response.equalsIgnoreCase("n")) {
                runGame = false;
            }else {
                generatedNumbers = false;
                lotteryDrawn = false;
            }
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
            System.out.println("This year does not register as a valid year. Please enter your birth year in numerical format (YYYY): ");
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

    public static void printMenu (){
        System.out.println("""
                *LOTTERY MENU*
                1. Manually pick your numbers
                2. Lucky dip
                3. Run the lottery
                4. Check if you won
                5. Change the lottery prizes
                6. Change the amount of numbers drawn
                """);
    }

    public static Integer[] getNumbers(int min, int max, int numbersDrawn) {
        Integer[] numbers = new Integer[numbersDrawn];
        Scanner input = new Scanner(System.in);

        for (int index = 0; index < numbersDrawn; ++index) {
            System.out.println("Choose your number for slot " + (index + 1) + ": " );
            int choice = input.nextInt();

            boolean invalidInput = true;

            while (invalidInput) {
                if (choice < min || choice > max) {
                    System.out.println("Invalid input. Please pick a number in between " + min + "-" + max);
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

    public static Integer[] generateComputerNumbers (int min, int max, int numbersDrawn, boolean bonusBall){
        Integer[] numbers = new Integer[numbersDrawn];
        Random random = new Random();

        for (int i = 0; i < numbersDrawn; ++i) {
            int pick = random.nextInt(max) + min;
            while (Arrays.asList(numbers).contains(pick)) {
                pick = random.nextInt(max) + min;
            }
            numbers[i] = pick;
        }

        return numbers;
    }

    public static Integer getBonusBall (int min, int max, String type) {
        Random random = new Random();

        Integer value = null;

        if (type.equalsIgnoreCase("user")) {
            Scanner input = new Scanner(System.in);

            System.out.println("The bonus ball can be any number between " + min + " and " + max + " (reapeats allowed)."
                    + "\nChoose your number for the bonus ball: ");
            value = input.nextInt();

            while (value < min || value > max ) {
                System.out.println("Invalid input. Please pick a number in between " + min + "-" + max);
                value = input.nextInt();
            }
        }
        if (type.equalsIgnoreCase("computer")){
            value = random.nextInt(max) + min;
        }

        return value;
    }

    public static String binaryQuestionValidation (String question) {
        System.out.println(question);
        Scanner input = new Scanner(System.in);

        String response = input.nextLine();
        while (!(response.equalsIgnoreCase("y") || response.equalsIgnoreCase("n"))) {
            System.out.println("Invalid input. Please enter a \"y\" for yes or \"n\" for no. ");
            response = input.nextLine();
        }

        return response;
    }

    public static boolean askForBonusBall() {
        Scanner input = new Scanner(System.in);

        System.out.println("Did you want to add a bonus ball to your draw? (y/n)");
        String addBonusBall = input.nextLine();

        while (!(addBonusBall.equalsIgnoreCase("y") || addBonusBall.equalsIgnoreCase("n"))) {
            System.out.println("Invalid input. Please enter \"y\" for yes or \"n\" for no: ");

            addBonusBall = input.nextLine();
        }

        return addBonusBall.equalsIgnoreCase("y");
    }

}
