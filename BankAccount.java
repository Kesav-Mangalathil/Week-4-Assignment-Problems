import java.util.Random;

public class BankAccount {
    String accountHolder;
    int accountNumber;
    double balance;

    public BankAccount() {
        accountHolder = "Unknown";
        accountNumber = new Random().nextInt(9000) + 1000; 
        balance = 0.0;
    }

    public BankAccount(String accountHolder) {
        this.accountHolder = accountHolder;
        accountNumber = new Random().nextInt(9000) + 1000; 
        balance = 0.0;
    }

    public BankAccount(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        accountNumber = new Random().nextInt(9000) + 1000; 
        this.balance = balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("Not enough balance!");
        }
    }

    public void displayAccount() {
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: ₹" + balance);
        System.out.println("--------------------------");
    }

    public static void main(String[] args) {
        BankAccount acc1 = new BankAccount();
        BankAccount acc2 = new BankAccount("Kesav");
        BankAccount acc3 = new BankAccount("Arjun", 5000);

        acc1.displayAccount();
        acc2.displayAccount();
        acc3.displayAccount();

        acc2.deposit(2000);
        acc2.withdraw(500);
        acc2.displayAccount();

        acc3.withdraw(6000); 
        acc3.deposit(1000);
        acc3.displayAccount();
    }
}
