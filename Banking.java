import java.util.Scanner;

public class Banking {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        CustomerDataAccess dao = new CustomerDataAccess();

        int customerId = 1;

        int choice = 0;

        while (choice != 5) {

            
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. View Transactions");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            if (choice == 1) {

    System.out.println("Current Balance : ₹" + dao.getBalance(customerId));

}
if (choice == 2) {

    System.out.print("Enter amount to deposit: ₹");
    double amount = sc.nextDouble();
    dao.deposit(customerId, amount);
    System.out.println("Amount deposited successfully!");

} else if (choice == 3) {

    System.out.print("Enter amount to withdraw: ₹");
    double amount = sc.nextDouble();
    dao.withdraw(customerId, amount);
    System.out.println("Amount withdrawn successfully!");

} else if (choice == 4) {

    dao.viewTransactions(customerId);

} else if (choice == 5) {

    System.out.println("Thank you for using the Banking System.");

}
else {

    System.out.println("Invalid choice. Please try again.");

}
        }

        sc.close();

    }

}