package CollegeJava;

class SavingsAccount extends Account {

    private double interestRate;

    SavingsAccount(int acceNo, double balance, double interestRate) {
        super(acceNo, balance);
        this.interestRate = interestRate;
    }


    void addInterest() {
        balance = balance + (balance * interestRate / 100);
    }

    public static void main(String[] args) {

        SavingsAccount s = new SavingsAccount(12345, 5000, 5);

        s.deposit(2000);
        s.addInterest();
        s.display();
    }
}