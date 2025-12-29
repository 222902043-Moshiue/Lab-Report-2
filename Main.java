class BankAccount {
    private String accountNumber;
    private String accountHolderName;
    private double balance;

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public void setBalance(double balance) {
        if (balance < 0) {
            System.out.println("Error: Balance cannot be negative.");
        } else {
            this.balance = balance;
        }
    }

    public double getBalance() {
        return balance;
    }
}

public class Main {
    public static void main(String[] args) {

        BankAccount acc1 = new BankAccount();
        BankAccount acc2 = new BankAccount();
        BankAccount acc3 = new BankAccount();

        acc1.setAccountNumber("A101");
        acc1.setAccountHolderName("Rahim");
        acc1.setBalance(5000);

        acc2.setAccountNumber("A102");
        acc2.setAccountHolderName("Karim");
        acc2.setBalance(10000);

        acc3.setAccountNumber("A103");
        acc3.setAccountHolderName("Salma");
        acc3.setBalance(-2000); // Invalid balance

        System.out.println("Account Details:");
        System.out.println(acc1.getAccountNumber() + " " + acc1.getAccountHolderName() + " " + acc1.getBalance());
        System.out.println(acc2.getAccountNumber() + " " + acc2.getAccountHolderName() + " " + acc2.getBalance());
        System.out.println(acc3.getAccountNumber() + " " + acc3.getAccountHolderName() + " " + acc3.getBalance());

        // Direct access like acc1.balance = 500; is not allowed (Compile-time error)
    }
