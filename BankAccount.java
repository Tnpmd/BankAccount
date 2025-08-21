public class BankAccount {
    private double balance = 0 ;

    //ฝากเงิน
    public synchronized void deposit(double amount){
        if (amount > 0) {
         balance += amount;   
        }
    }

    //ถอนเงิน
    public synchronized void withdraw(double amount){
        if (balance >= amount && amount > 0) {
            balance -= amount;
        }
    }

    public double getBalance(){
        return balance;
    }
}
