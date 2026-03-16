import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        boolean exitCode = false;
        Scanner input = new Scanner(System.in);
        System.out.println("Enter Username");
        String userName = input.nextLine();
        Bank user = new Bank(userName);
        System.out.println("Current Balance: " + user.getBalance());

        while(!exitCode) {
            System.out.println("1. Deposit 2. Withdraw 3. Get Balance");
            int selection = input.nextInt();
            switch (selection){
                case 1:
                    System.out.println("How much would you like to deposit? ");
                    int cashDeposit = input.nextInt();
                    user.depost(cashDeposit);
                    break;
                case 2:
                    System.out.println("How much would you like to withdraw? ");
                    int cashWithdraw = input.nextInt();
                    user.withdraw(cashWithdraw);
                    break;
                default:
                    break;


            }
            System.out.println("New Balance Report: " + user.getBalance());

            System.out.println("Exit? 1. Yes 2. No");
            int choice = input.nextInt();
            if(choice == 1){
                exitCode = true;
            }
        }
    }
}