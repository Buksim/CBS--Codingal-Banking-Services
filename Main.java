import java.util.Scanner;

public class Main {
    static double Balance = 0;
    public static void main(String[] args) {
        Scanner Scanner = new Scanner(System.in);
        int Choice;
        System.out.println("=== Welcome to the Codingal Banking Service ===");
        do {
            System.out.println("\n1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Please select an option: ");
            Choice = Scanner.nextInt();
            switch (Choice) {
                case 1:
                    Deposit(Scanner);
                    break;
                case 2:
                    Withdraw(Scanner);
                    break;
                case 3:
                    CheckBalance(Scanner);
                    break;
                case 4:
                    System.out.println("Thank you for using the Codingal Banking Service. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        } while (Choice != 4);

        Scanner.close();
    }

    static void Deposit(Scanner Scanner) {
        System.out.print("Enter amount to deposit: ");
        double Amount = Scanner.nextDouble();
        if (Amount > 0) {
            Balance += Amount;
            System.out.println("Successfully deposited: $" + Amount);
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }

    static void Withdraw(Scanner Scanner) {
        System.out.print("Enter amount to withdraw: ");
        double Amount = Scanner.nextDouble();
        if (Amount > 0 && Amount <= Balance) {
            Balance -= Amount;
            System.out.println("Withdrawal Successful: $" + Amount);
        } else {
            System.out.println("Insufficient balance or Invalid Amount.");
        }
    }

    static void CheckBalance() {
        System.out.println("Current Balance: $" + Balance);
    }
}
