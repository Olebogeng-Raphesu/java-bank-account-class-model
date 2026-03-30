public class App {
    public static void main(String[] args) {

        BankAccount acc1 = new BankAccount("ACC001", "Lebo Raphesu");
        BankAccount acc2 = new BankAccount("ACC002", "Yandi Zexu");
        BankAccount acc3 = new BankAccount("ACC003", "Teddy Grasboi");

        acc1.deposit(1200);
        acc1.deposit(1800);
        acc1.withdraw(200);

        acc2.deposit(5000);
        acc2.withdraw(1200);
        acc2.withdraw(6000);

        acc3.deposit(750);
        acc3.withdraw(100);
        acc3.deposit(250);

        System.out.println(acc1);
        System.out.println(acc2);
        System.out.println(acc3);
    }
}