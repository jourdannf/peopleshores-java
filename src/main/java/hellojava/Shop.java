package hellojava;

public class Shop {
    public static void main(String[] args) {
        InventoryItem item1 = new InventoryItem("shoes");
        Sale firstSale = new Sale(item1, 30, -1);

        Double total = totalCost(firstSale);

        if (total == null) {
            System.out.println("Error!");
        }else {
            System.out.println("I bought " + firstSale.item().name() + " for " + total + " dollars.");
        }

    }

    public static Double totalCost(Sale s) {
        if (s.quantity() <= 0) {
            return null;
        }

        double fullPrice = s.price() * s.quantity();

        if (s.quantity() > 10) {
            fullPrice -= fullPrice * 0.2;
        } else if (s.quantity() > 5) {
            fullPrice -= fullPrice * 0.1;
        }

        return fullPrice;
    }

    record InventoryItem (String name) {}
    public record Sale (InventoryItem item, int price, int quantity) {}
}
