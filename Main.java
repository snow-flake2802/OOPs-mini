public class Main {

    public static void main(String[] args) {

        BankAccount account1 =
            new BankAccount("Rahul", 1001, 5000);

        BankAccount account2 =
            new BankAccount("Priya", 1002, 8000);

        account1.displayDetails();
        account2.displayDetails();

        account1.deposit(2000);
        account1.withdraw(1000);

        System.out.println("Current balance: " + account1.getBalance());

        SavingsAccount savings =
            new SavingsAccount("Priya", 1002, 8000);
        
         CurrentAccount current =
            new CurrentAccount("Rahul", 1003, 3000);

        savings.deposit(2000);
        savings.calculateInterest();
        System.out.println(savings.getBalance());

        savings.withdraw(9000);
        current.withdraw(7000);

        System.out.println("Savings balance: " + savings.getBalance());
        System.out.println("Current balance: " + current.getBalance());

    }
}
