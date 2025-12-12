package hellojava;
import java.util.Scanner;

public class AgeChecker {
    public static void main(String[] args) {
        //make this into a method that's called in a while loop
        //

        Scanner input = new Scanner(System.in);
        System.out.println("Please enter your age: ");

        String txt = input.nextLine();

        while (!txt.equals("exit")){
            int age = Integer.parseInt(txt);
            if (age >= 18) {
                System.out.println("You are old enough.");
            }else {
                int ageLeft = 18 - age;

                if (ageLeft == 1) {
                    System.out.println("You must be 1 year older to enter.");
                }else {
                    System.out.println("You must be " + ageLeft + " years older to enter.");
                }
            }
            System.out.println("Please enter your age: ");
            txt = input.nextLine();
        }


    }
}
