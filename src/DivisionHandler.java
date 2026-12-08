import java.util.Scanner;

public class DivisionHandler {

    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the first number");

        int a = input.nextInt();

        System.out.println("Enter the second number");



        int b = input.nextInt();

        DivisionHandler obj = new DivisionHandler();

        try{
            int result = obj.divide(a, b);
            System.out.println(result);
        }catch (ArithmeticException e){
            System.out.println(e.getMessage());
        }finally {
            System.out.println("Division operation completed.");
        }


    }

    public int divide(int a , int b){

        if(b == 0){
            throw new ArithmeticException("Cannot divide by zero");
        }

        return a / b;
    }
}
