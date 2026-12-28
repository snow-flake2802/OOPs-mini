class CurrentAccount extends BankAccount implements AccountOperations {                     // child class to represent a current account

    CurrentAccount(String name, long number, double amount) {
        super(name, number, amount);
    }
    @Override
    public void withdraw(double amount) {
        if (amount > 0 && amount <= getBalance() + 5000) {
            super.withdraw(amount);
            System.out.println("Withdrawal successful!");
        } else {
            System.out.println("Overdraft limit exceeded!");
        }
    }
}