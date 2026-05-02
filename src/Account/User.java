package Account;

public class User {
    String name;
    Account account;

    User(String name) {
        this.name = name;
    }

    public void pay(double amount){
        account.withdraw(amount);
    }

    public void transfer(Account to, double amount){
        account = to;

    }
}
