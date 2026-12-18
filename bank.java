public class bank {
    String name;
    long account_number;
    double balance;

    void displaydetails() {
        System.out.println("Account holder's name: " + name);
        System.out.println("Account number: " + account_number);
        System.out.println("Account balance: " + balance);
    }

    public static void main(String[] args) {
        bank b1 = new bank();
        b1.name = "Arun";
        b1.account_number = 115479739;
        b1.balance = 250006.89;
        b1.displaydetails();

    }
}
