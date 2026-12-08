public class Main {

    public static void main(String[] args) {

        BankAccount ba = new BankAccount("Gaurav",500.00);

        BankAccount ba1 = new BankAccount("Vijay",1000.00);

        System.out.println("Gaurav initial balance: " + ba.getBalance());
        System.out.println("Vijay initial balance: " + ba1.getBalance());


        double result  = ba.deposit(500);

        double result1  = ba1.deposit(500);

        System.out.println("Deposit 500 to Gaurav  " + result);
        System.out.println("Deposit 500 to Vijay  " + result1);

        ba.withdraw(200);
        ba1.withdraw(2000);

//        ba.deposit(0);
//        ba.deposit(-100);
//
//        ba.withdraw(0);
//        ba.withdraw(-100);

        System.out.println("Gaurav final balance: " + ba.getBalance());
        System.out.println("Vijay final balance: " + ba1.getBalance());


       
    }
}