import java.util.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

class Product {
    private int id;
    private String name;
    private double costPrice;
    private double sellingPrice;
    private int stock;

    public Product(int id, String name, double costPrice,
                   double sellingPrice, int stock) {
        this.id = id;
        this.name = name;
        this.costPrice = costPrice;
        this.sellingPrice = sellingPrice;
        this.stock = stock;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getCostPrice() { return costPrice; }
    public double getSellingPrice() { return sellingPrice; }
    public int getStock() { return stock; }

    public boolean addStock(int quantity) {
        if (quantity <= 0 || quantity > Integer.MAX_VALUE - stock)
            return false;

        stock += quantity;
        return true;
    }

    public boolean removeStock(int quantity) {
        if (quantity <= 0 || quantity > stock)
            return false;

        stock -= quantity;
        return true;
    }

    public void display() {
        System.out.printf(
                "%-8d %-18s %-12.2f %-12.2f %-8d%n",
                id, name, costPrice, sellingPrice, stock
        );
    }
}

abstract class Transaction {
    protected int productId;
    protected int quantity;
    protected LocalDate date;
    protected double amount;

    public Transaction(int productId, int quantity,
                       LocalDate date, double amount) {
        this.productId = productId;
        this.quantity = quantity;
        this.date = date;
        this.amount = amount;
    }

    public LocalDate getDate() {
        return date;
    }

    public double getAmount() {
        return amount;
    }

    public abstract void display();
}

class Purchase extends Transaction {
    public Purchase(int id, int quantity,
                    LocalDate date, double amount) {
        super(id, quantity, date, amount);
    }

    @Override
    public void display() {
        System.out.printf(
                "PURCHASE | Date: %s | Product ID: %d | " +
                        "Quantity: %d | Amount: Rs. %.2f%n",
                date, productId, quantity, amount
        );
    }
}

class Shipping extends Transaction {
    public Shipping(int id, int quantity,
                    LocalDate date, double amount) {
        super(id, quantity, date, amount);
    }

    @Override
    public void display() {
        System.out.printf(
                "SHIPPING | Date: %s | Product ID: %d | " +
                        "Quantity: %d | Amount: Rs. %.2f%n",
                date, productId, quantity, amount
        );
    }
}

class Inventory {
    private ArrayList<Product> products;
    private ArrayList<Transaction> transactions;
    private Scanner sc;

    private double totalPurchaseCost = 0;
    private double totalSales = 0;
    private double costOfGoodsSold = 0;

    public Inventory() {
        products = new ArrayList<>();
        transactions = new ArrayList<>();
        sc = new Scanner(System.in);

        products.add(new Product(101, "Notebook", 30, 40, 50));
        products.add(new Product(102, "Pen", 5, 10, 100));
        products.add(new Product(103, "Bag", 300, 450, 20));
    }

    private Product findProduct(int id) {
        for (Product p : products) {
            if (p.getId() == id)
                return p;
        }
        return null;
    }

    private int readPositiveInt(String message) {
        while (true) {
            System.out.print(message);
            try {
                int value = Integer.parseInt(sc.nextLine().trim());
                if (value > 0)
                    return value;
                System.out.println("Enter a positive number.");
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid whole number.");
            }
        }
    }

    private LocalDate readDate() {
        while (true) {
            System.out.print("Enter date (YYYY-MM-DD): ");
            try {
                return LocalDate.parse(sc.nextLine().trim());
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date. Try again.");
            }
        }
    }

    public void listProducts() {
        System.out.println("\n--- ALL PRODUCTS ---");
        System.out.printf("%-8s %-18s %-12s %-12s %-8s%n",
                "ID", "Name", "Cost Price", "Sell Price", "Stock");

        for (Product p : products)
            p.display();
    }

    public void productInfo() {
        int id = readPositiveInt("Enter product ID: ");
        Product p = findProduct(id);

        if (p == null) {
            System.out.println("Product not found.");
            return;
        }

        System.out.println("\nProduct ID: " + p.getId());
        System.out.println("Product Name: " + p.getName());
        System.out.println("Cost Price: Rs. " + p.getCostPrice());
        System.out.println("Selling Price: Rs. " + p.getSellingPrice());
        System.out.println("Available Stock: " + p.getStock());
    }

    public void purchaseProduct() {
        int id = readPositiveInt("Enter product ID: ");
        Product p = findProduct(id);

        if (p == null) {
            System.out.println("Product not found.");
            return;
        }

        int qty = readPositiveInt("Enter purchase quantity: ");
        if (!p.addStock(qty)) {
            System.out.println("Stock limit exceeded.");
            return;
        }

        LocalDate date = readDate();
        double amount = qty * p.getCostPrice();

        totalPurchaseCost += amount;

        transactions.add(new Purchase(id, qty, date, amount));

        System.out.printf("Purchase successful! Total cost: Rs. %.2f%n",
                amount);
    }

    public void shipProduct() {
        int id = readPositiveInt("Enter product ID: ");
        Product p = findProduct(id);

        if (p == null) {
            System.out.println("Product not found.");
            return;
        }

        int qty = readPositiveInt("Enter quantity to ship/sell: ");

        if (qty > p.getStock()) {
            System.out.println("Insufficient stock!");
            return;
        }

        LocalDate date = readDate();

        double saleAmount = qty * p.getSellingPrice();
        double cost = qty * p.getCostPrice();

        p.removeStock(qty);
        totalSales += saleAmount;
        costOfGoodsSold += cost;

        transactions.add(new Shipping(id, qty, date, saleAmount));

        System.out.printf("Shipping successful! Sale amount: Rs. %.2f%n",
                saleAmount);
    }

    public void balanceStock() {
        listProducts();

        long totalItems = 0;
        for (Product p : products)
            totalItems += p.getStock();

        System.out.println("Total units in stock: " + totalItems);
    }

    public void profitLoss() {
        double result = totalSales - costOfGoodsSold;

        System.out.printf("%nTotal purchase cost recorded: Rs. %.2f%n",
                totalPurchaseCost);
        System.out.printf("Total sales: Rs. %.2f%n", totalSales);
        System.out.printf("Cost of goods sold: Rs. %.2f%n",
                costOfGoodsSold);

        if (result > 0)
            System.out.printf("Gross Profit: Rs. %.2f%n", result);
        else if (result < 0)
            System.out.printf("Gross Loss: Rs. %.2f%n", -result);
        else
            System.out.println("No gross profit or loss.");

        System.out.println(
                "Note: Other expenses are not included."
        );
    }

    public void purchaseReport() {
        System.out.println("\n--- PURCHASE REPORT ---");
        LocalDate from = readDate();
        LocalDate to = readDate();

        if (from.isAfter(to)) {
            System.out.println("Start date must be before end date.");
            return;
        }

        boolean found = false;
        double total = 0;

        System.out.println("Purchases from " + from + " to " + to);

        for (Transaction t : transactions) {
            if (t instanceof Purchase &&
                    !t.getDate().isBefore(from) &&
                    !t.getDate().isAfter(to)) {

                t.display();
                found = true;
                total += t.getAmount();
            }
        }

        if (found)
            System.out.printf("Total purchases: Rs. %.2f%n", total);
        else
            System.out.println("No purchases found in this date range.");
    }

    public void menu() {
        int choice;

        do {
            System.out.println("\n===== INVENTORY MANAGEMENT SYSTEM =====");
            System.out.println("1. List all products");
            System.out.println("2. Display product information");
            System.out.println("3. Purchase products");
            System.out.println("4. Shipping / Sell products");
            System.out.println("5. Balance stock");
            System.out.println("6. Profit and loss calculation");
            System.out.println("7. Purchase report (from-to dates)");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid menu number.");
                choice = -1;
                continue;
            }

            switch (choice) {
                case 1:
                    listProducts();
                    break;
                case 2:
                    productInfo();
                    break;
                case 3:
                    purchaseProduct();
                    break;
                case 4:
                    shipProduct();
                    break;
                case 5:
                    balanceStock();
                    break;
                case 6:
                    profitLoss();
                    break;
                case 7:
                    purchaseReport();
                    break;
                case 0:
                    System.out.println("Thank you for using the system!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 0);

        sc.close();
    }
}

public class InventoryManagementSystem {
    public static void main(String[] args) {
        Inventory store = new Inventory();
        store.menu();
    }
}
