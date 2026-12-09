public class Main {

    public static void main(String[] args) {
//
//        BankAccount ba = new BankAccount("Gaurav",500.00);
//
//        BankAccount ba1 = new BankAccount("Vijay",1000.00);
//
//        System.out.println("Gaurav initial balance: " + ba.getBalance());
//        System.out.println("Vijay initial balance: " + ba1.getBalance());
//
//
//        double result  = ba.deposit(500);
//
//        double result1  = ba1.deposit(500);
//
//        System.out.println("Deposit 500 to Gaurav  " + result);
//        System.out.println("Deposit 500 to Vijay  " + result1);
//
//        ba.withdraw(200);
//        ba1.withdraw(2000);

//        ba.deposit(0);
//        ba.deposit(-100);
//
//        ba.withdraw(0);
//        ba.withdraw(-100);

//        System.out.println("Gaurav final balance: " + ba.getBalance());
//        System.out.println("Vijay final balance: " + ba1.getBalance());

//            try{
//                Student std = new Student("Gaurav", 500, 1);
//                std.setMarks(0);
//                System.out.println("Gaurav's marks: " + std.getMarks());
//                std.displayDetails();
//
//
//                String schoolName = Student .getSchoolname();
//                System.out.println("Students school name is " +  schoolName);
//
//            } catch (IllegalArgumentException e) {
//                System.out.println("Student creation failed: " + e.getMessage());
//            }
//
//
//            Student std1 = new Student("Vijay", 85, 2);
//            try {
//                std1.setMarks(105);
//            } catch (IllegalArgumentException e) {
//                System.out.println("Marks update failed: " + e.getMessage());
//            }
//            System.out.println("Vijay's marks: " + std1.getMarks());
//            std1.displayDetails();


//        BankAccount2 test = new BankAccount2("Gaurav", 100);
//
//        try {
//            test.deposit(500);
//        } catch (IllegalArgumentException e) {
//            System.out.println("Deposit failed: " + e.getMessage());
//        }
//
//        try {
//            test.withdraw(200);
//        } catch (IllegalStateException e) {
//            System.out.println("Deposit failed: " + e.getMessage());
//        }
//
//
//
//        double bal = test.getBalance();
//
//        String holder = test.getAccountHolder();
//
//        System.out.println("Current amount in account " + bal + " Account Holder name " + holder);
//
//
//
//        BankAccount2 test1 = new BankAccount2("Vijay", 100);
//
//        try {
//            test1.deposit(600);
//        } catch (IllegalArgumentException e) {
//            System.out.println("Deposit failed: " + e.getMessage());
//        }
//        try {
//            test1.withdraw(900);
//        } catch (IllegalStateException e) {
//            System.out.println("Deposit failed: " + e.getMessage());
//        }
//
//
//
//
//        double bal1 = test1.getBalance();
//
//        String holder1 = test1.getAccountHolder();
//
//        System.out.println("Current amount in account " + bal1 + " Account Holder name " + holder1);
//
//

        Student1 fin = new Student1("Gaurav");
        fin.addSubject("Java");
        fin.addSubject("SQL");
        fin.addSubject("Spring Boot");
        fin.displayDetails();

    }
}