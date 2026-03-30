public class BankAccount {

    private String accountNumber;
    private String ownerName;
    private double balance;
    private int transactionCount;

    public BankAccount(String accountNumber, String ownerName) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = 0.0;
        this.transactionCount = 0;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public double getBalance() {
        return balance;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid deposit amount.");
            return;
        }

        balance += amount;
        transactionCount++;
        System.out.println("Deposit successful: R" + String.format("%.2f", amount));
    }

    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
            return false;
        }

        if (amount > balance) {
            System.out.println("Insufficient funds available.");
            return false;
        }

        balance -= amount;
        transactionCount++;
        System.out.println("Withdrawal successful: R" + String.format("%.2f", amount));
        return true;
    }

    @Override
    public String toString() {
        return "==============================\n" +
                "\tBANK ACCOUNT\n" +
                "==============================\n" +
                "Account:\t\t" + accountNumber + "\n" +
                "Owner:\t\t\t" + ownerName + "\n" +
                "Balance:\t\tR" + String.format("%.2f", balance) + "\n" +
                "Transactions:\t" + transactionCount + "\n" +
                "==============================";
    }
}