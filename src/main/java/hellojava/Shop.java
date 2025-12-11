package hellojava;

public class Shop {
    public static void main(String[] args) {
        InventoryItem item1 = new InventoryItem("shoes");
        Sale firstSale = new Sale(item1, 30);

        System.out.println("I bought " + firstSale.item().name() + " for " + firstSale.price() + " dollars.");
    }

    record InventoryItem (String name) {}
    record Sale (InventoryItem item, int price) {}
}
