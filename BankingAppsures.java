import java.util.Scanner;
class BankAccount {
    private String accountHolder;
    private double balance;
    public BankAccount(String accountHolder, double initialDeposit) {
        this.accountHolder = accountHolder;
        if (initialDeposit < 0) {
            System.out.println("Initial deposit can't be negative. Setting balance to 0.");
            this.balance = 0;
        } else {
            this.balance = initialDeposit;
        }
    }
     public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: $" + amount);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }
    public void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient funds! Withdrawal canceled.");
        } else if (amount <= 0) {
            System.out.println("Invalid withdrawal amount!");
        } else {
            balance -= amount;
            System.out.println("Withdrawn: $" + amount);
        }
    }
    public double getBalance() {
        return balance;
    }
    public String getAccountHolder() {
        return accountHolder;
    }
}
public class BankingAppsures {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
         System.out.println("Welcome to Simple Banking App!");
        System.out.print("Enter your name to create an account: ");
        String name = scanner.nextLine();
         System.out.print("Enter initial deposit amount: ");
        double initialDeposit = scanner.nextDouble();
         BankAccount account = new BankAccount(name, initialDeposit);
          int choice;
        do {
            System.out.println("\nHello, " + account.getAccountHolder() + "! What would you like to do?");
            System.out.println("1. Deposit Money");
            System.out.println("2. Withdraw Money");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Enter your choice (1-4): ");
              choice = scanner.nextInt();
               switch (choice) {
                case 1:
                    System.out.print("Enter amount to deposit: ");
                    double depositAmount = scanner.nextDouble();
                    account.deposit(depositAmount);
                    break;
               case 2:
                    System.out.print("Enter amount to withdraw: ");
                    double withdrawAmount = scanner.nextDouble();
                    account.withdraw(withdrawAmount);
                    break;
                case 3:
                    System.out.printf("Your current balance is: $%.2f\n", account.getBalance());
                    break;

                case 4:
                    System.out.println("Thank you for using Simple Banking App. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice! Please enter 1-4.");
                    break;
            }
        } while (choice != 4);

        scanner.close();
    }
}
