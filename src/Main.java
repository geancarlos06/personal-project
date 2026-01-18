//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

CustomerAccount man1 = new CustomerAccount();

man1.deposit(100);
man1.deposit(100);
man1.getBalance();
man1.withdraw(200);
man1.getBalance();
man1.deleteAccount();
man1.deposit(100);

man1.getStatus();
System.out.println(man1.getBalance());
    }
}