package OOP;

class Bank {
    String owner;
    double balance;

    void deposit(double amount) {
        balance += amount;
        System.out.println("New balance: " + balance);
    }

    void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Not enough balance");
        } else {
            balance -= amount;
            System.out.println("New balance: " + balance);
        }
    }

    void showBalance() {
        System.out.println("Owner: " + owner);
        System.out.println("Balance: " + balance);
    }
}

public class BankAccount {
    public static void main(String[] args) {
        Bank account = new Bank();
        account.owner = "yase";   
        account.balance = 500;

        account.showBalance();
        account.deposit(200);
        account.withdraw(100);
        account.withdraw(1000); // لاختبار رسالة الرصيد غير كافٍ
    }
}