public class BankAccount {
    private double balance;

    public BankAccount(){
        this.balance = 0.0;
    }

    public void deposit(double n){
        System.out.println("Deposited " + n + " PLN");
        this.balance += n;
    }

    public void withdraw(double n){
        if((this.balance - n) < 0){
            System.out.println("Not enougth money to withdraw");
        }
        else{
            System.out.println("Withdrawed " + n + " PLN");
            this.balance -= n;
        }
        
    }

    public double getBalance(){
        double out = this.balance;
        return out;
    }
}
