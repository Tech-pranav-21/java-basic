import java.util.Scanner;

public class PairedNumberSequence {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n value :- ");

        int n = sc.nextInt();

        for( int i = 1 ; i<=n ; i++ ){
            System.out.print(i + " " + (n - i) + " ");
        }

        sc.close();
    }
}
