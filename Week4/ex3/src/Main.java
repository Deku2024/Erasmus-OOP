public class Main {
    public static void main(String[] args){
        BankAccount myAccount = new BankAccount();
        System.out.println("Initial balance " + myAccount.getBalance() + " PLN");
        System.out.println("Try to withdraw more than is in the account");
        myAccount.withdraw(200.0);
        myAccount.deposit(1000.52);
        myAccount.withdraw(200.0);

        System.out.println("Final balance " + myAccount.getBalance() + " PLN");

    }
}
