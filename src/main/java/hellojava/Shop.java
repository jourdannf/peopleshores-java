package hellojava;

public class Shop {
    public static void main(String[] args) {
        InventoryItem item1 = new InventoryItem("shoes");
        Sale firstSale = new Sale(item1, 30, 2);

        int fullPrice = firstSale.price() * firstSale.quantity();

        System.out.println("I bought " + firstSale.item().name() + " for " + fullPrice + " dollars.");
    }

    record InventoryItem (String name) {}
    record Sale (InventoryItem item, int price, int quantity) {}
}
