package CollegeJava;

class PremiumAccount extends SavingsAccount {

    PremiumAccount(int acceNo, double balance, double interestRate) {
        super(acceNo, balance, interestRate);
    }

    void addBonus(double bonus) {
        balance = balance + bonus;
    }

    public static void main(String[] args) {

        PremiumAccount p = new PremiumAccount(1001, 10000, 5);

        p.deposit(2000);

        p.addInterest();

        p.addBonus(500);

        p.display();
    }
}