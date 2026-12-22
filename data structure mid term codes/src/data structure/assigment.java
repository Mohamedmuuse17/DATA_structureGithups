
package ch3stack;

import java.util.Scanner;

public class assigment {

    // 1. ORDER CLASS
    static class Order {
        private int orderId;
        private String username;
        private String foodName;
        private double price;

        public Order(int orderId, String username,
                     String foodName, double price) {
            this.orderId = orderId;
            this.username = username;
            this.foodName = foodName;
            this.price = price;
        }

        public int getOrderId() {
            return orderId;
        }

        public String getUsername() {
            return username;
        }

        public String getFoodName() {
            return foodName;
        }

        public double getPrice() {
            return price;
        }
    }

    // 2. CIRCULAR QUEUE CLASS
    static class CircularQueue {

        private Order[] queue;
        private int front;
        private int rear;
        private int size;
        private int capacity;

        public CircularQueue(int capacity) {
            this.capacity = capacity;
            queue = new Order[capacity];

            front = 0;
            rear = -1;
            size = 0;
        }

        // Add Order
        public void addOrder(Order order) {

            if (size == capacity) {
                System.out.println("Queue is full!");
                return;
            }

            rear = (rear + 1) % capacity;
            queue[rear] = order;
            size++;

            System.out.println("Order added successfully!");
        }

        // Display All Orders
        public void displayAllOrders() {

            if (size == 0) {
                System.out.println("No orders available.");
                return;
            }

            System.out.println("\n========== ALL ORDERS ==========");

            System.out.printf("%-12s %-15s %-15s %-10s%n",
                    "Order ID", "Username", "Food", "Price");

            for (int i = 0; i < size; i++) {
                int index = (front + i) % capacity;
                displayOrdersInRow(queue[index]);
            }
        }

        // Display First Order
        public void displayFirstOrder() {

            if (size == 0) {
                System.out.println("Queue is empty.");
                return;
            }

            System.out.println("\nFIRST ORDER:");
            displayOrdersInRow(queue[front]);
        }

        // Display Last Order
        public void displayLastOrder() {

            if (size == 0) {
                System.out.println("Queue is empty.");
                return;
            }

            System.out.println("\nLAST ORDER:");
            displayOrdersInRow(queue[rear]);
        }

        // Count Orders
        public void countOrders() {
            System.out.println("\nTotal pending orders: " + size);
        }

        // Search Order By ID
        public void searchOrderById(int id) {

            boolean found = false;

            for (int i = 0; i < size; i++) {

                int index = (front + i) % capacity;

                if (queue[index].getOrderId() == id) {

                    System.out.println("\nORDER FOUND:");
                    displayOrdersInRow(queue[index]);

                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("Order ID not found.");
            }
        }

        // Display Order In Row
        public void displayOrdersInRow(Order order) {

            System.out.printf("%-12d %-15s %-15s $%-9.2f%n",
                    order.getOrderId(),
                    order.getUsername(),
                    order.getFoodName(),
                    order.getPrice());
        }

        // Process First Order (FIFO)
        public void processFirstOrder() {

            if (size == 0) {
                System.out.println("No orders to process.");
                return;
            }

            System.out.println("\nProcessing order:");
            displayOrdersInRow(queue[front]);

            queue[front] = null;

            front = (front + 1) % capacity;
            size--;

            if (size == 0) {
                front = 0;
                rear = -1;
            }
        }
    }

    // 3. MAIN METHOD
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        CircularQueue restaurant = new CircularQueue(10);

        System.out.println("================================");
        System.out.println(" RESTAURANT ORDER MANAGEMENT");
        System.out.println("================================");

        // Ask Number Of Orders
        System.out.print("How many orders do you want to enter? ");
        int numberOfOrders = input.nextInt();

        if (numberOfOrders < 0 || numberOfOrders > 10) {
            System.out.println("Enter a number between 0 and 10.");
            input.close();
            return;
        }

        // Receive Customer Orders
        for (int i = 0; i < numberOfOrders; i++) {

            System.out.println("\nEnter Order " + (i + 1));

            System.out.print("Order ID: ");
            int id = input.nextInt();
            input.nextLine();

            System.out.print("Username: ");
            String username = input.nextLine();

            System.out.print("Food Name: ");
            String food = input.nextLine();

            System.out.print("Price: ");
            double price = input.nextDouble();

            Order order = new Order(id, username, food, price);

            restaurant.addOrder(order);
        }

        // Display All Orders
        restaurant.displayAllOrders();

        // Display First Order
        restaurant.displayFirstOrder();

        // Display Last Order
        restaurant.displayLastOrder();

        // Count Orders
        restaurant.countOrders();

        // Search Order
        System.out.print("\nEnter Order ID to search: ");
        int searchId = input.nextInt();

        restaurant.searchOrderById(searchId);

        input.close();
    }
}
