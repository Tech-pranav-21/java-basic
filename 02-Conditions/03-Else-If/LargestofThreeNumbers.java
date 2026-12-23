import java.util.Scanner;

public class LargestofThreeNumbers {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("1st Number :- ");
        int x = sc.nextInt();

        System.out.print("2nd Number :- ");
        int y = sc.nextInt();

        System.out.print("3rd Number :- ");
        int z = sc.nextInt();

        int largest = Math.max(x, Math.max(y, z));
        System.out.println("Largest number :- " + largest);
        sc.close();

    }
}
