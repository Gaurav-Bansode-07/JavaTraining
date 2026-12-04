import java.util.Scanner;

public class PrimeNumberCheck {

    public static void main(String[] args){

        Scanner inp = new Scanner(System.in);
        System.out.println("Enter a Number");
        int number = inp.nextInt();
        boolean result = primeNumberCheck(number);
        System.out.println(result);
    }

    public static boolean primeNumberCheck(int number){
        boolean isPrime = true;
        if(number<=1){
            System.out.println("The number is neither prime nor composite.");
            return false;
        }
        for(int i=2; i <= Math.sqrt(number); i++ ){
            if(number % i == 0){
                isPrime = false;
                break;
            }
        }

        return isPrime;
    }
}
