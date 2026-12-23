import java.util.Scanner;

public class SimpleInterest {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Principal :- ");
        int p = sc.nextInt();

        System.out.print("Rate :- ");
        int r = sc.nextInt();

        System.out.print("Time taken :- ");
        int t = sc.nextInt();

        double interest = (double) p * r * t / 100;
        System.out.print("Simple Interest :- " + interest);

        sc.close();

    }
}
