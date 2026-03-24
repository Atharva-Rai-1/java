import java.util.Scanner;

public class Project1 {
    public static void main(String[] args) {
        Transactiontype ta = new Transactiontype();
        Scanner sc = new Scanner(System.in);

        // 1. Get the transfer amount from the user
        System.out.print("Enter amount to transfer: ");
        double amountToTransfer = sc.nextDouble();

        // 2. Select the payment method
        System.out.println("\nSelect Payment Method:");
        System.out.println("1: Credit Card");
        System.out.println("2: Debit Card");
        System.out.println("3: Net Banking");
        System.out.print("Choice: ");
        int choice = sc.nextInt();

        // 3. Process based on choice
        if (choice == 1) {
            System.out.print("ENTER CVV: ");
            int cvv = sc.nextInt();
            System.out.print("ENTER Card Number: ");
            String cardnumber = sc.next();
            ta.transfer(cvv, cardnumber, amountToTransfer);

        } else if (choice == 2) {
            System.out.print("ENTER Card Number: ");
            String cardnumber = sc.next();
            System.out.print("ENTER PIN: ");
            int pin = sc.nextInt();
            ta.transfer(cardnumber, pin, amountToTransfer);

        } else if (choice == 3) {
            System.out.print("ENTER USERNAME: ");
            String username = sc.next();
            System.out.print("ENTER Password: ");
            int password = sc.nextInt();
            ta.transfer(username, password, amountToTransfer);

        } else {
            System.out.println("Invalid selection. Please restart.");
        }

        sc.close();
    }
}

class Transactiontype {
    double balance = 100000.0; // Starting balance

    // Overloaded method for Credit Card
    void transfer(int cvv, String cardNum, double tAmount) {
        System.out.println("\n--- Processing Credit Card ---");
        if (tAmount > balance) {
            System.out.println("Error: Credit limit exceeded. Balance is " + balance);
        } else {
            balance -= tAmount;
            System.out.println("Success! Card " + cardNum + " charged: $" + tAmount);
            System.out.println("Remaining Balance: $" + balance);
        }
    }

    // Overloaded method for Debit Card
    void transfer(String cardNum, int pin, double tAmount) {
        System.out.println("\n--- Processing Debit Card ---");
        if (tAmount > balance) {
            System.out.println("Error: Insufficient funds in account. Balance is " + balance);
        } else {
            balance -= tAmount;
            System.out.println("Success! Account " + cardNum + " debited: $" + tAmount);
            System.out.println("Remaining Balance: $" + balance);
        }
    }

    // Overloaded method for Net Banking
    void transfer(String user, int pass, double tAmount) {
        System.out.println("\n--- Processing Net Banking ---");
        if (tAmount > balance) {
            System.out.println("Error: Amount exceeds available balance of " + balance);
        } else {
            balance -= tAmount;
            System.out.println("Success! User " + user + " transferred: $" + tAmount);
            System.out.println("Remaining Balance: $" + balance);
        }
    }
}
