package CollegeJava;

class PremiumAccount extends SavingsAccount {

    PremiumAccount(int acceNo, double balance, double interestRate) {
        super(acceNo, balance, interestRate);
    }

    void addBonus(double bonus) {
        balance = balance + bonus;
    }
}