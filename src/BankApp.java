import java.util.Scanner;

public class BankApp{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BankAccount account = null;

        System.out.println("Welcome to Banking Application");
        System.out.println("1. Savings Account");
        System.out.println("2. Current Account");
        System.out.print("Choose Account Type: ");
        int choice = sc.nextInt();

        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Account Holder Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Initial Balance: ");
        double balance = sc.nextDouble();

        if (choice == 1) {
            account = new SavingsAccount(accNo, name, balance);
        } else if (choice == 2) {
            account = new CurrentAccount(accNo, name, balance);
        }

        int option;
        do {
            System.out.println("\n1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Account Details");
            System.out.println("5. Exit");
            System.out.print("Choose Option: ");
            option = sc.nextInt();

            switch (option) {
                case 1:
                    System.out.print("Enter Amount: ");
                    account.deposit(sc.nextDouble());
                    break;
                case 2:
                    System.out.print("Enter Amount: ");
                    account.withdraw(sc.nextDouble());
                    break;
                case 3:
                    account.checkBalance();
                    break;
                case 4:
                    account.displayAccountDetails();
                    break;
                case 5:
                    System.out.println("Thank you for using Banking App");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        } while (option!= 5);

        sc.close();
    }
}