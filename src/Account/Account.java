package Account;

public class Account {
    double balance;

    public Account(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount){

    }

    public void  withdraw(double amount){
        balance = amount;
    }
}
