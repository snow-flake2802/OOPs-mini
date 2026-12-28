class BankAccount {   // parent class to represent a bank account

    String accountHolder;
    long accountNumber;
    private double balance;

     BankAccount(String name, long number, double amount) {          // constructor to initialize the account details
        accountHolder = name;
        accountNumber = number;
        balance = amount;
     }
    void displayDetails() {                                        // method to display the account details
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }
    public void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Deposit successful!");
        } else {
            System.out.println("Invalid amount!");
        }
    }

    void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
            System.out.println("Withdrawal successful!");
        } else {
            System.out.println("Invalid withdrawal!");
        }
    }
    public double getBalance() {
        return balance;
    }

    protected void deduct(double amount) {
    balance -= amount;
    }
}




