import java.util.Scanner;
public class ArithmeticProgression {
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);

        System.out.print("Enter n Value :- ");
        int n = sc.nextInt();

        for (long value = 2, count = 0; count < n; value += 3, count++)
        {
            System.out.print(value + " ");
        }

        sc.close();
    }
}
