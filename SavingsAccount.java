class SavingsAccount extends BankAccount implements AccountOperations {                  // child class to represent a savings account

    SavingsAccount(String name, long number, double amount) {
        super(name, number, amount);
    }

    void calculateInterest() {
        System.out.println("Calculating savings interest...");
    }

    @Override
    public void withdraw(double amount) {
        if (amount > 0 && amount <= getBalance()) {
            super.withdraw(amount);
        } else {
            System.out.println("Savings account: Insufficient balance!");
        }
    }
}