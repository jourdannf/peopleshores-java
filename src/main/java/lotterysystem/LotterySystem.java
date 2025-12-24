package lotterysystem;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

record User (String name, int bdayMonth, int bdayDay, int bdayYr) {};
record Ticket (User player, Integer[] ticket, boolean usedBonusBall, Integer bonusBall){};
record UserPrize (User player, int prizeAmt){};

public class LotterySystem {
    public static void main(String[] args) {
        boolean runGame = true;
        Ticket[] tickets = new Ticket[500];
        User[] players = new User[500];
        int playersCount = 0;
        User currentPlayer = null;

        while (runGame) {

            do {
                currentPlayer = getUserInfo();
            } while (ageIsWrong(currentPlayer));

            players[playersCount] = currentPlayer;
            ++playersCount;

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
            boolean askedAboutLotteryNums = false;
            int ticketIndex = 0;
            UserPrize[] userPrizes = new UserPrize[500];

            System.out.println("It's time to start the lottery!");

            while (keepPlaying) {

                printMenu();

                Scanner input = new Scanner(System.in);
                int menuOpt = input.nextInt();
                input.nextLine();

                if (menuOpt == 1 || menuOpt == 2) {

                    //handling if there's more than one player for current round
                    if (playersCount > 1) {
                        System.out.println("Who's grabbing a ticket? ");
                        String p = input.nextLine();

                        //while you can't find p, ask person to input player
                        currentPlayer = findPlayer(p, players, playersCount);

                        while (currentPlayer == null) {
                            System.out.println("""
                                    The name you entered is not in our system.
                                    Did you want to add a new player? (y/n)
                                    """);

                            String addNewPlayer = input.nextLine();

                            while (!(addNewPlayer.equalsIgnoreCase("y") || addNewPlayer.equalsIgnoreCase("n"))) {
                                System.out.println("Invalid input. Please enter \"y\" for yes or \"n\" for no: ");

                                addNewPlayer = input.nextLine();
                            }

                            if (addNewPlayer.equalsIgnoreCase("y")) {
                                System.out.println("Follow the menu instructions to add an additional player. ");
                                break;
                            }else {
                                System.out.println("Try again. Enter the name of a valid player in our system to proceed: ");
                            }

                            currentPlayer = findPlayer(input.nextLine(), players, playersCount);
                        }
                    }

                    //check if user has already answered questions that would pertain to this round
                    //amount drawn, min and max
                    //keep playing keeps track of the round we're on
                    if (!askedAboutLotteryNums) {
                        System.out.println("How many numbers did you want to be drawn on the ticket."); // ask for numbersDrawn
                        numbersDrawn = input.nextInt();

                        while (numbersDrawn < 5) {
                            System.out.println("The amount of numbers that can be drawn can't be less than five. Please try again.");
                            numbersDrawn = input.nextInt();
                        }

                        System.out.println("Our lottery system allows for users to pick the range of numbers they want to pick from.");
                        System.out.println("Please pick a minimum you want to start your range at: ");
                        min = input.nextInt();

                        System.out.println("Please pick a maximum you want to end your range at: ");
                        max = input.nextInt();

                        while (max - min < numbersDrawn || min > max) {
                            System.out.println("The range between the minimum and maximum must be at least " + numbersDrawn + " and the minimum must be less than the maximum. Please try again.");
                            System.out.println("Please pick a minimum you want to start your range at: ");
                            min = input.nextInt();

                            System.out.println("Please pick a maximum you want to end your range at: ");
                            max = input.nextInt();
                        }

                        askedAboutLotteryNums = true;
                    }

                    bonusBall = askForBonusBall();

                    System.out.println("Pick " + numbersDrawn + "lottery numbers that range from " + min + "-" + max);

                    if (menuOpt == 1) {
                        ticket = getNumbers(min, max, numbersDrawn);
                        ticketBonusBall = bonusBall ? getBonusBall(min, max, "user") : null;
                    }else {
                        ticket = generateComputerNumbers(min, max, numbersDrawn, bonusBall);
                        ticketBonusBall = bonusBall ? getBonusBall(min, max, "computer") : null;
                    }

                    Ticket playerTicket = new Ticket(currentPlayer, ticket, bonusBall, ticketBonusBall);
                    tickets[ticketIndex] = playerTicket;
                    ++ticketIndex;

                    System.out.println("Ok," + currentPlayer.name() + " so your lottery numbers are " + Arrays.toString(ticket)
                            + (bonusBall ? "\nAnd your bonus ball is " + ticketBonusBall : ""));
                    generatedNumbers = true;

                }else if (menuOpt == 3) {
                    if (!lotteryDrawn && generatedNumbers) {
                        System.out.println("Calculating...");

                        lottery = generateComputerNumbers(min, max, numbersDrawn, bonusBall);

                        lotteryBonusBall = bonusBall ? getBonusBall(min, max, "computer") : null;

                        System.out.println("The winning lottery numbers are: " + Arrays.toString(lottery) +
                                (bonusBall ? "\nAnd the bonus ball is " + lotteryBonusBall : ""));

                        //Calculate correctAns for each ticket

                        for (int i = 0; i < playersCount; i ++) {
                            //calculate correctAns
                            int prize = prizeForPlayer(players[i], tickets, ticketIndex, lottery, lotteryBonusBall, winningAmount, numbersDrawn);
                            userPrizes[i] = new UserPrize(players[i], prize);
                        }

                        lotteryDrawn = true;
                    }else if (!generatedNumbers) {
                        System.out.println("You haven't drawn your numbers yet. Please pick your lottery tickets first.");
                    }else {
                        System.out.println("The lottery has already been run.");
                    }
                } else if (menuOpt == 4) {

                    if (generatedNumbers && lotteryDrawn) {

                        User playerChecking = currentPlayer;
                        boolean getPrizeMoney = true;

                        while(getPrizeMoney) {
                            if (playersCount > 1) {
                                System.out.println("Which player did you want to check the winnings for? (Enter \"done\" when you're done checking for prizes)");

                                String response = input.nextLine();
                                if (response.equalsIgnoreCase("done")) {
                                    break;
                                }

                                playerChecking = findPlayer(response, players, playersCount);

                                while (playerChecking == null) {
                                    System.out.println("Player not found in our system. Please enter a valid name: ");
                                    response = input.nextLine();

                                    playerChecking = findPlayer(response, players, playersCount);
                                }
                            }else {
                                getPrizeMoney = false;
                            }

                            //Grab all the tickets of the user playing
                            Ticket[] pTickets = findTicketsForPlayer(playerChecking, tickets,ticketIndex);

                            System.out.println(playerChecking.name() +", your lottery ticket numbers are: ");
                            int index = 0;

                            for (Ticket t : pTickets) {
                                if (t == null) {
                                    break;
                                }

                                System.out.println(index+1 + ": " + Arrays.toString(t.ticket()) +
                                        (t.usedBonusBall() ? " and your bonus ball is " + t.bonusBall() : ""));
                                ++index;
                            }

                            System.out.println("The winning lottery numbers are: " + Arrays.toString(lottery) +
                                    (bonusBall ? "\nAnd your bonus ball is " + lotteryBonusBall : ""));

                            //bonus ball: if you get 5 or more correct + a bonus ball, there's a separate prize

                            Integer prize = findPlayerPrize(playerChecking, userPrizes);
                            if (prize == null) {
                                System.out.println("It doesn't look like that player submitted any tickets for the lottery. Please check the winnings for a different player.");
                            }else if (prize == -1) {
                                System.out.println("Congrats! You won jackpot!");
                            }else {
                                System.out.println("Congrats! You won £"+ prize +".");
                            }

                        }

                        keepPlaying = false;
                        //change this bc what if more than one player wants to check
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
                    do {
                        players[playersCount] = getUserInfo();
                    } while (ageIsWrong(players[playersCount]));

                    ++playersCount;

                }else {
                    System.out.println("Invalid input. Please enter a valid number from the menu option. ");
                }
            }
            System.out.println("Did you want to restart the game? (y/n)");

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
                playersCount = 0;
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

        LocalDate date = LocalDate.now();

        while (!ageCheck) {
            int potentialAge = date.getYear() - player.bdayYr();

            if (potentialAge < 18 || potentialAge > 100) {
                System.out.println("You do not meet the age requirements for this game. Please try again.");
                return true;
            }else if (potentialAge == 18) {
                if (player.bdayMonth() == date.getMonthValue() && player.bdayDay() > date.getDayOfMonth()) {
                    System.out.println("You do not meet the age requirements for this game. Please try again.");
                    return true;
                }else if (player.bdayMonth() > date.getMonthValue()) {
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
                6. Add another player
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

    static User findPlayer(String target, User[] players, int playersLength) {
        for (int i = 0; i < playersLength; ++i) {
            if (players[i].name().equalsIgnoreCase(target)) {
                return players[i];
            }
        }
        return null;
    }

    //a function that tallies together the prize for a specific player
    //returns -1 if player gets jackpot; otherwise returns prize total for player
    static int prizeForPlayer(User player, Ticket[] tickets, int ticketCount, Integer[] lottery,
                              Integer lotteryBonusBall, int[] winningAmt, int numbersDrawn) {
        int prize = 0;

        //find all the tickets that belong to that player
        Ticket[] pTickets = findTicketsForPlayer(player, tickets, ticketCount);

        for (Ticket ticket : pTickets) {
            if (ticket == null){
                break;
            }

            int correctAns = 0;

            for (Integer num : ticket.ticket()) {
                if (Arrays.asList(lottery).contains(num)) {
                    ++correctAns;
                }
            }

            if (correctAns < 2){
                prize += 0;
            }else if (correctAns == numbersDrawn) {
                return -1;
            }else {
                if (correctAns >= 5) {
                    prize += winningAmt[3];

                    if (ticket.usedBonusBall()) {
                        prize += (Arrays.asList(lottery).contains(ticket.bonusBall()) || lotteryBonusBall == ticket.bonusBall()) ? 50 : 0;
                    }

                }else {
                    prize += winningAmt[correctAns - 2];
                }
            }
        }

        return prize;
    }

    static Ticket[] findTicketsForPlayer(User player, Ticket[] tickets, int ticketCount) {

        Ticket[] playerTickets = new Ticket[ticketCount];
        int index = 0;

        for (Ticket ticket : tickets) {
            if (ticket == null) {
                break;
            }

            if (ticket.player().equals(player)) {
                playerTickets[index] = ticket;
                ++index;
            }
        }

        return playerTickets;
    }

    static Integer findPlayerPrize(User player, UserPrize[] userPrizes) {
        for (UserPrize prize : userPrizes) {
            if (prize.player().equals(player)) {
                return prize.prizeAmt();
            }
        }

        return null;
    }


}
