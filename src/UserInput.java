import java.util.Scanner;

public class UserInput {

    public static void main(String[]args){

        UserInput AgeWeightInput = new UserInput();
        AgeWeightInput.AgeWeightCalculator();
    }

    public void AgeWeightCalculator(){
        Scanner input = new Scanner(System.in);

        System.out.println("Enter your age");

        int age = input.nextInt();

        System.out.println("Enter your weight");

        double weight = input.nextDouble();

        input.close();

        System.out.println("Your age is: " + age);
        System.out.println("Your weight is: " + weight);

    }

}
