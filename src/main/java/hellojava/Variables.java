package hellojava;

public class Variables {
    public static void main(String[] args) {
        int number = 5;
        int result = number + 3;
        System.out.println(result);

        String toPrint = "Your result is " + result;
        System.out.println(toPrint);

        double decResult = number + 5.32;
        System.out.println(decResult);

        boolean var = true;
        System.out.println(var);

        Double d = 5.2;
        int i = d.intValue();
        System.out.println(i);
    }
}
