public class CustomerAccount {
    //atributos
    private int id;
    private static int nextId = 1;
    private String userName;
    private boolean status;
    private double balance;

    //metodo construtor
    public CustomerAccount(){
      this.id = nextId;
      nextId ++; //adiciona mais 1 para gerar id diferente.
      this.status = true;
      this.balance = 0;
    }

    //encapsulamento
    public int getId() {
        return id;
    }

    public String getUserName(){
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public boolean getStatus(){
        return status;
    }
    public void setStatus(){
        this.status = status;
    }

    public double getBalance(){
        return  balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }


    //metodos
    public void withdraw(double valueWitchdraw) {
        if (status && balance > 0 && balance >= valueWitchdraw) {
            balance -= valueWitchdraw;
            System.out.printf("Witchdrawl of $ %.2f%n successfully completed.", valueWitchdraw);


        } else if (status || balance > 0 || balance >= valueWitchdraw){
            System.out.println("Check if the account is open, has a balance, and if the witchdrawl amount is greater than the balance ");
        }else{
            System.out.println("Account is inative");
        }
    }
    public void deposit(double valueDeposit){
        if(status){
            balance += valueDeposit;
            System.out.printf(" $ %.2f%n amount deposited successfully. ",valueDeposit);

        }else{
            System.out.println("Account is inative");
        }
    }
    public void deleteAccount(){
        if (balance == 0 && status){
            status = false;
            System.out.println("Account desativad");

        } else {
            System.out.println("The account cannot be deactivated yet.");
        }
    }


}
