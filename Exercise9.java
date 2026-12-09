//Create BankAccount class with balance and withdraw method. Throw custom InsufficientBalanceException if withdrawal exceeds available balance.

public class Exercise9 {
    public static void main(String[] args) {
        BankAccount obj = new BankAccount();
        try {
            obj.withdraw(5000);
        } catch (InsufficientBalanceException e) {
            System.out.println(e.getMessage());
        }
    }
}

class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}

class BankAccount {
    double balance = 10000;

    public void withdraw(double amount)
            throws InsufficientBalanceException {
        if (amount <= 0) {
            System.out.println("AMOUNT MUST BE GREATER THAN ZERO");
        }
        if (amount > balance) {
            System.out.println("INSUFFICIENT BALANCE.  AVAILABLE BALANCE: " + balance);
        }
        balance -= amount;
        System.out.println("WITHDRAWAL SUCCESSFUL. BALANCE AVAILABLE: " + balance);
    }
}
