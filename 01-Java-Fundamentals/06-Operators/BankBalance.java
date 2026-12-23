public class BankBalance {
    public static void main(String[] args)
    {
        double accountBalance = 5000.00;
        System.out.println("Initial Balance: INR " + accountBalance);

        // Deposit INR 1000 using the += operator
        double depositAmount = 1000.00;
        accountBalance += depositAmount;

        // Display the updated balance
        System.out.println("Deposit Amount: INR " + depositAmount);
        System.out.println("Updated Balance: INR " + accountBalance);
    }
}

