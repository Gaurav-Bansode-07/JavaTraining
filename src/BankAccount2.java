public class BankAccount2 {

    private String accountHolder;
    private double balance;

    public double getBalance() {
        return balance;
    }

    public String getAccountHolder(){
        return accountHolder;
    }

    BankAccount2(String accountHolder, double balance){
        this.balance = balance;
        this.accountHolder = accountHolder;
    }

    public void deposit(double number){
        if(number<=0){
            throw new IllegalArgumentException(" Invalid Number ");
        }
        this.balance += number;
        System.out.println(" Amount " + number + " Deposited Successfully ");

    }

    public void withdraw(double number){
        if(number<=0){
            throw new IllegalArgumentException(" Invalid Number ");
        }
        if(number > balance){
            throw new IllegalStateException(" Amount exceeds the current balance. ");
        }
        this.balance  -= number;

        System.out.println("Amount " + number + " Withdraw Successfull ");

    }
}


