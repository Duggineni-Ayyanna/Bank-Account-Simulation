import java.util.ArrayList;
import java.util.Scanner;

public class BankAccount {
    private double balance;
    public BankAccount() {
        this.balance = 0.0;
    }
    public void deposit(double amount) {
                    balance += amount;

    }
    public void withdraw(double amount) {
        if(balance>=amount){
            balance -= amount;
        }
    }
    public void showBalance() {
        System.out.println(balance);
    }
    public static   void main(String[] args) {
        ArrayList<String> trasactions = new ArrayList<>();
        BankAccount bankAccount = new BankAccount();
        Scanner input = new Scanner(System.in);
        boolean running = true;
        while (running) {
            System.out.println("Enter 1.To Deposit 2.To Withdraw 3.To Show Balance 4.To Show Transactions 5.To Exit ");
            int choice = input.nextInt();
            if (choice == 1) {
                System.out.println("Enter amount to deposit");
                double amount = input.nextDouble();
                bankAccount.deposit(amount);
                trasactions.add("Deposited Amount : " + amount );
            }
            if (choice == 2) {
                System.out.println("Enter amount to withdraw");
                double amount = input.nextDouble();
                bankAccount.withdraw(amount);
                trasactions.add("Withdrawl Amount : " + amount );
            }
            if (choice == 3) {
                System.out.println("---Your Balance ---");
                bankAccount.showBalance();
            }
            if (choice == 4) {
                System.out.println("---Transactions ---");
                for (String transaction : trasactions){
                    System.out.println(transaction);
                }
            }
            if (choice == 5) {
                System.out.println("You choosed to exit");
                running = false;
            }
        }
    }

}
