import java.util.Scanner;
public class dowhileloop {
    public static void main(String[] args) {
       // String continueTransaction;
        int balance = 1000;
        int withdrawalAmount;
        Scanner scanner = new Scanner(System.in);
        String continueTransaction;
        do {
            System.out.println("Your current balance is: $" + balance);
            System.out.print("Enter amount to withdraw: $");
            withdrawalAmount = scanner.nextInt();
            if (withdrawalAmount <= balance) {
                balance -= withdrawalAmount;
                System.out.println("Transaction successful! You withdrew: $" + withdrawalAmount);
                System.out.println("Your new balance is: $" + balance);
            } else {
                System.out.println("Insufficient balance! Your balance is: $" + balance);
            }

// Ask if the user wants to perform another transaction
            System.out.print("Do you want to perform another transaction? (yes/no): ");
            continueTransaction = scanner.next();
        } while (continueTransaction.equalsIgnoreCase("yes"));
        System.out.println("Thank you for using our ATM. Goodbye!");
        scanner.close();
    }
}
