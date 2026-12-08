import java.util.Scanner;

public class NumberOperations {

    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Please enter a Number:");
        if (!input.hasNextInt()) {
            System.out.println("Invalid input. Please enter digits only.");
            return;
        }

        int number = input.nextInt();

        if(number<0 ){
            String message = "Please enter a valid number";
            System.out.println(message);
            return;
        }

        printSquare(number);
    }

    public static void printSquare(int number){
            int square =  number * number;
            System.out.println(square);
    }
}
