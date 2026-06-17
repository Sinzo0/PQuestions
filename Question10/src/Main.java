public class Main {
    public static void main(String[] args) {

        BankAccount acc = new BankAccount(1000);

        acc.showBalance();
        acc.withdraw(300);
        acc.showBalance();

        acc.withdraw(1500); // overdrawing
        acc.withdraw(-100); // negative amount
    }
}