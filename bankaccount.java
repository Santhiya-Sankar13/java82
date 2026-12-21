public class bankaccount {
    private double balance;

    public void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Amount deposited:" + balance);
        } else {
            System.out.println("Ivalid deposite amount");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
            System.out.println("Amount withdraw:" + amount);
        } else {
            System.out.println("Invalid");
        }
    }

    public void display() {
        System.out.println("Current balance:" + balance);
    }

    public static void main(String[] args) {
        bankaccount account = new bankaccount();
        account.deposit(5000);
        account.withdraw(2000);
        account.display();
    }
}