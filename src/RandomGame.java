import java.util.Random;
import java.util.Scanner;

public class RandomGame {

    public static void main(String[] args){

        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        int guess;
        int attempts = 0;
        int min=1;
        int max=100;
        int randomNumber = random.nextInt(min,max + 1);



        System.out.println("Number guessing game");
        System.out.println("Guess a number between 1 -  10");


        do{
            System.out.print("Enter a guess: ");
            guess = scanner.nextInt();
            attempts++;

            if(guess< randomNumber){
                System.out.println("Too low try again");
            } else if (guess> randomNumber) {
                System.out.println("Too high try again");
            }else{
                System.out.println("You have won the game the correct no is " + randomNumber);
                System.out.println("Number of attempts: " +  attempts);
            }
        }while(guess!=randomNumber);





        scanner.close();

    }
}
