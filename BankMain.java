import java.util.Scanner;

public class BankMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter account number: ");
        String accNo = sc.nextLine();
        System.out.print("Enter account holder name: ");
        String accHolder = sc.nextLine();
        System.out.print("Enter initial balance: ");
        double initialBalance = Double.parseDouble(sc.nextLine());

        BankAccount account = new BankAccount(accNo, accHolder, initialBalance);
        boolean running = true;

        while(running) {
            System.out.println("\n--- Bank Menu ---");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Print Transactions");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch(choice) {
                case 1:
                    System.out.print("Enter deposit amount: ");
                    double dep = Double.parseDouble(sc.nextLine());
                    account.deposit(dep);
                    break;
                case 2:
                    System.out.print("Enter withdraw amount: ");
                    double wit = Double.parseDouble(sc.nextLine());
                    account.withdraw(wit);
                    break;
                case 3:
                    System.out.println("Current balance: " + account.getBalance());
                    break;
                case 4:
                    account.printTransactions();
                    break;
                case 5:
                    running = false;
                    System.out.println("Thank you for banking with us!");
                    break;
                default:
                    System.out.println("Invalid choice, try again.");
            }
        }

        sc.close();
    }
}