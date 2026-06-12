import java.util.Scanner;

public class Banking {

    public static void checkBalance(double balance) {
        System.out.println("Your balance is: ₹" + balance);
    }

    public static double deposit(double balance, double amount) {
        balance = balance + amount;
        return balance;
    }

    public static double withdraw(double balance, double amount) {
        balance = balance - amount;
        return balance;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double balance = 1000.0;
        int choice = 0;

        while (choice != 4) {

            System.out.println("\n=== BANKING SYSTEM ===");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            if (choice == 1) {

                checkBalance(balance);

            } else if (choice == 2) {

                System.out.print("Enter amount to deposit: ₹");
                double amount = sc.nextDouble();

                balance = deposit(balance, amount);

                System.out.println("Deposit successful.");
                System.out.println("New balance: ₹" + balance);

            } else if (choice == 3) {

                System.out.print("Enter amount to withdraw: ₹");
                double amount = sc.nextDouble();

                if (amount <= balance) {

                    balance = withdraw(balance, amount);

                    System.out.println("Withdrawal successful.");
                    System.out.println("Remaining balance: ₹" + balance);

                } else {

                    System.out.println("Insufficient balance.");

                }

            } else if (choice == 4) {

                System.out.println("Thank you for using our banking system.");

            } else {

                System.out.println("Invalid choice. Please try again.");

            }
        }

        sc.close();
    }
}