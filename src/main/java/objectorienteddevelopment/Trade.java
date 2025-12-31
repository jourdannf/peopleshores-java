package objectorienteddevelopment;

public class Trade {
    private String id;
    private String symbol;
    private int quantity;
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

class TradeTest {

    public static void main(String[] args) {
        Trade t = new Trade("T1", "APPL", 500, 2.46);

        t.setPrice(-1.2);
        t.setPrice(2.69);
    }
}
