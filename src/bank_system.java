import java.util.Scanner;

class BalanceException extends Exception {
    BalanceException(String msg) {
        super(msg);
    }
}

public  class bank_system {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Savings Account");
        System.out.println("2. Current Account");
        System.out.print("Choose Account Type: ");
        int type = sc.nextInt();

        if (type == 1)
            System.out.println("Savings Account Created");
        else
            System.out.println("Current Account Created");

        System.out.print("Enter Balance: ");
        double balance = sc.nextDouble();

        System.out.println("\n1. Deposit");
        System.out.println("2. Withdraw");
        System.out.print("Enter Choice: ");
        int choice = sc.nextInt();

        if (choice == 1) {
            System.out.print("Enter Amount: ");
            double amount = sc.nextDouble();

            balance = balance + amount;
            System.out.println("Updated Balance = " + balance);
        }

        else if (choice == 2) {
            System.out.print("Enter Amount: ");
            double amount = sc.nextDouble();

            try {
                if (amount > balance) {
                    throw new BalanceException("Insufficient Balance!");
                }

                balance = balance - amount;
                System.out.println("Updated Balance = " + balance);

            } catch (BalanceException e) {
                System.out.println(e.getMessage());
            }
        }

        System.out.println("Final Balance = " + balance);

    }
}