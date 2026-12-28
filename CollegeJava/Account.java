package CollegeJava;

class Account {

    protected int acceNo;
    protected double balance;

    Account(int acceNo, double balance) {
        this.acceNo = acceNo;
        this.balance = balance;
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Amount deposited successfully");
        } else {
            System.out.println("Enter positive amount");
        }
    }

    void display() {
        System.out.println("Account Number: " + acceNo);
        System.out.println("Balance: " + balance);
    }

    public static void main(String[] args) {
        Account a = new Account(12345, 5000);
        a.deposit(2000);
        a.display();
    }
}