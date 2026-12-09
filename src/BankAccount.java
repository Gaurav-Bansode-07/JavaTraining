
public class BankAccount {
    private String accountHolder;

    private double balance;

    BankAccount(String accountHolder, double initialBalance){

        this.accountHolder = accountHolder;
        this.balance = initialBalance;

    }

    public double deposit(double number){

        if(number<=0){
            System.out.println("Amount rejected");
        }else{
            balance +=number;
            System.out.println("Deposit is successful");
        }
        return balance;
    }
    public void withdraw(double number){
        if(number<=0){
            System.out.println("Invalid amount");
        } else if (number>balance) {
            System.out.println("insufficient funds");
        } else{
            balance -= number;
            System.out.println("Amount deducted successfully");
        }
    }

    public double getBalance(){
        return balance;
    }

    public String getAccountHolder(){
        return accountHolder;
    }
}
