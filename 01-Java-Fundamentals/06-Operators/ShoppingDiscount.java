import java.util.Scanner;

public class ShoppingDiscount {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Price :- ");
        int price = sc.nextInt();

        if (price < 0) {
            System.out.println("Price cannot be negative.");
            sc.close();
            return;
        }

        int discount = 200;
        if (price >= discount) {
            price -= discount;
            System.out.println("Discount applied: " + discount);
        } else {
            System.out.println("No discount applied for prices below " + discount);
        }

        System.out.println("Final price: " + price);

        sc.close();
    }
}
