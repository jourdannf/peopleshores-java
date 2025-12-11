package hellojava;

public class Shop {
    public static void main(String[] args) {
        InventoryItem item1 = new InventoryItem("shoes");
        Sale firstSale = new Sale(item1, 30, 12);

        System.out.println("I bought " + firstSale.item().name() + " for " + totalCost(firstSale) + " dollars.");
    }

    public static double totalCost(Sale s) {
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
