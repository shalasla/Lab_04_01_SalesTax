public class Main {
    public static void main(String[] args) {
        double price = 49.99; // Example price
        double taxRate = 0.05;
        double salesTax = price * taxRate;

        System.out.println("Purchase Price: $" + price);
        System.out.println("Sales Tax (5%): $" + salesTax);
    }
}