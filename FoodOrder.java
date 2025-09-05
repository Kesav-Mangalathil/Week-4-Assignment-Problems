public class FoodOrder {
    String customerName;
    String foodItem;
    int quantity;
    double price;

    static final double FIXED_RATE = 150.0; // price per item

    public FoodOrder() {
        customerName = "Unknown";
        foodItem = "Unknown";
        quantity = 0;
        price = 0.0;
    }

    public FoodOrder(String foodItem) {
        this.customerName = "Unknown";
        this.foodItem = foodItem;
        this.quantity = 1;
        this.price = FIXED_RATE;
    }

    public FoodOrder(String foodItem, int quantity) {
        this.customerName = "Unknown";
        this.foodItem = foodItem;
        this.quantity = quantity;
        this.price = quantity * FIXED_RATE;
    }

    public FoodOrder(String customerName, String foodItem, int quantity) {
        this.customerName = customerName;
        this.foodItem = foodItem;
        this.quantity = quantity;
        this.price = quantity * FIXED_RATE;
    }

    public void printBill() {
        System.out.println("\n--- Food Order Bill ---");
        System.out.println("Customer: " + customerName);
        System.out.println("Food Item: " + foodItem);
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Price: ₹" + price);
        System.out.println("-----------------------");
    }

    public static void main(String[] args) {
        FoodOrder order1 = new FoodOrder();
        FoodOrder order2 = new FoodOrder("Burger");
        FoodOrder order3 = new FoodOrder("Pizza", 2);
        FoodOrder order4 = new FoodOrder("Kesav", "Pasta", 3);

        order1.printBill();
        order2.printBill();
        order3.printBill();
        order4.printBill();
    }
}
