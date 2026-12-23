public class Table {
    public static void main(String[] args)
    {
        System.out.println("Table of 17");

        // Loop break 154 times

        for(int i=17 ; i<=170 ; i++) {
            if (i % 17 == 0) System.out.print(i+ " ");
        }

        System.out.println("");

        //Loop break 10 Time
        for(int i=17 ; i<=170 ; i=(i+17)){
            System.out.print(i+ " ");
        }
    }
}
