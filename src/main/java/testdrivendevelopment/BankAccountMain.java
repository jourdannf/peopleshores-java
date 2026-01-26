package testdrivendevelopment;
//these are unit tests

public class BankAccountMain {
    public static void main(String[] args) {
        depositTest();
        depositNegativeTest();

        withdrawTest();
        withdrawNegativeTest();

        transferTest();
        transferNegativeTest();
        transferMoreTest();
    }

    public static void depositTest() {
        BankAccount b = new BankAccount(100, "Alice");
        b.deposit(100);
        assert b.getBalance() == 200;
    }

    public static void depositNegativeTest() {
        BankAccount b = new BankAccount(100, "Alice");
        b.deposit(-100);
        assert b.getBalance() == 100;
    }

    public static void withdrawTest() {
        BankAccount b = new BankAccount(100, "Alice");
        b.withdraw(20);
        assert b.getBalance() == 80;
    }

    public static void withdrawNegativeTest() {
        BankAccount b = new BankAccount(100, "Alice");
        b.withdraw(-50);
        assert b.getBalance() == 100;
    }

    public static void transferNegativeTest() {
        BankAccount b = new BankAccount(100, "Alice");
        BankAccount c = new BankAccount(100, "Tom");

        assert !b.transfer(c, -20);
    }

    public static void transferTest() {
        BankAccount b = new BankAccount(100, "Alice");
        BankAccount c = new BankAccount(100, "Tom");

        assert b.transfer(c, 50);
    }

    public static void transferMoreTest() {
        BankAccount b = new BankAccount(100, "Alice");
        BankAccount c = new BankAccount(100, "Tom");

        assert !b.transfer(c, 150);
    }
}
