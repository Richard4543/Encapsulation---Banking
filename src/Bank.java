public class Bank {
    private String name;
    private int balance;

    public Bank(String name){
        this(name, 0);
    }
    public Bank(String name, int balance){
        this.name = name;
        this.balance = balance;
    }

    public void depost(int cash){
        this.balance += cash;
        System.out.println("Cash deposited. New Balance: " + this.balance);

    }

    public void withdraw(int cash){
        this.balance -= cash;
        System.out.println("Cash withdrew. New Balance: " + this.balance);

    }

    public int getBalance() {
        return balance;
    }
}
