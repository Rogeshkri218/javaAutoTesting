class BankAccount {
    private double balance; // ✅ MUST

    BankAccount(double b) {
        balance = b;
    }

    void deposit(double amt) {
        balance += amt;
    }

    void withdraw(double amt) {
        if(amt <= balance)
            balance -= amt;
    }

    double getBalance() {
        return balance;
    }
}

public class Encapsulation {
    public static void main(String[] args) {

        BankAccount acc = new BankAccount(5000);
        acc.deposit(2000);   
        acc.withdraw(1500);  

        System.out.println(acc.getBalance());
    }
}