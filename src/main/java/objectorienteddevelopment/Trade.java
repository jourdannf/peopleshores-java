package objectorienteddevelopment;

public class Trade {
    private String id;
    private String symbol;
    private int quantity;

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getSymbol() {
        return symbol;
    }

    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    private double price;

    public Trade(String id, String symbol, int quantity, double price) {
        this.id = id;
        this.symbol = symbol;
        this.quantity = quantity;
        this.price = price;
    }

    public Trade(String id, String symbol, int quantity) {
        this(id, symbol, quantity, 0.00);
    }

    public void setPrice(double price) {
        if (price < 0) {
            System.out.println("Prices must be positive values. Please try again.");
        }else {
            this.price = price;
        }
    }

    @Override
    public String toString() {
        return "Trade{" +
                "id='" + id + '\'' +
                ", symbol='" + symbol + '\'' +
                ", quantity=" + quantity +
                ", price=" + price +
                '}';
    }


}

class Account {
    private double value;

    void setValue(Trade t) {
        value += t.getPrice() * t.getQuantity();
    }

    double getValue(){
        return value;
    }
}

class Trader {
  private String name;
  private Account account;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Account getAccount() {
        return account;
    }

    public void setAccount(Account account) {
        this.account = account;
    }

    public Trader (String name) {
      this.name = name;
      this.account = new Account();
  }

  void addTrade(Trade t) {
      account.setValue(t);
  }
}

//class TradeTest {
//
//    public static void main(String[] args) {
//        Trade t = new Trade("T1", "APPL", 500, 2.46);
//
//        t.setPrice(-1.2);
//        t.setPrice(2.69);
//    }
//}

class TraderTest {
    public static void main(String[] args) {
        Trader trader = new Trader("Jourdann");
        Trade t1 = new Trade("T1", "APPL", 3, 1.25);
        Trade t2 = new Trade("T2", "SMSNG", 10, 2.00);

        trader.addTrade(t1);
        System.out.println("Value is: " + trader.getAccount().getValue());
        trader.addTrade(t2);
        System.out.println("Value is " + trader.getAccount().getValue());
    }
}
