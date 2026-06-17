class BankAccount {
    private double balance;

    BankAccount(double balance) {
        this.balance = balance;
    }

    public void withdraw(double amt) {
        if (amt > 0 && amt <= balance) {
            balance -= amt;
            System.out.println("Withdrawn: " + amt);
        } else {
            System.out.println("Invalid withdrawal.");
        }
    }

    public void showBalance() {
        System.out.println("Balance: " + balance);
    }
}

