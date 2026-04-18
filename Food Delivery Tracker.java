import java.util.ArrayList;
import java.util.Scanner;

// Order class
class Order {
    int orderId;
    String customerName;
    String foodItem;
    String status;

    public Order(int orderId, String customerName, String foodItem) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.foodItem = foodItem;
        this.status = "Preparing";
    }

    public void displayOrder() {
        System.out.println("Order ID: " + orderId);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Food Item: " + foodItem);
        System.out.println("Delivery Status: " + status);
        System.out.println("-----------------------------");
    }
}

// Main Tracker Class
public class FoodDeliveryTracker {

    static ArrayList<Order> orders = new ArrayList<>();
    static int orderCounter = 1;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=== Food Delivery Tracker ===");
            System.out.println("1. Place Order");
            System.out.println("2. View Orders");
            System.out.println("3. Update Delivery Status");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Customer Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Food Item: ");
                    String food = sc.nextLine();

                    Order newOrder = new Order(orderCounter++, name, food);
                    orders.add(newOrder);

                    System.out.println("Order placed successfully!");
                    break;

                case 2:
                    if (orders.isEmpty()) {
                        System.out.println("No orders found.");
                    } else {
                        for (Order order : orders) {
                            order.displayOrder();
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Order ID to update: ");
                    int id = sc.nextInt();

                    boolean found = false;
                    for (Order order : orders) {
                        if (order.orderId == id) {
                            sc.nextLine();
                            System.out.print("Enter new status (Preparing/Out for Delivery/Delivered): ");
                            order.status = sc.nextLine();
                            System.out.println("Status updated!");
                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("Order not found.");
                    }
                    break;

                case 4:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 4);

        sc.close();
    }
}