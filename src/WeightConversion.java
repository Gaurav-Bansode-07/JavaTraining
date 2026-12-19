import com.sun.security.jgss.GSSUtil;

import java.util.Scanner;

public class WeightConversion {

    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        double weight;
        double newWeight;

        int choice;

        System.out.println("Weight Conversion program");
        System.out.println("1: lbs to kgs");
        System.out.println("2: kgs to lbs");


        System.out.print("Chose an option: ");
        choice = scanner.nextInt();

        if(choice == 1){
            System.out.print("Enter the weight in lbs: ");
            weight = scanner.nextDouble();

            newWeight = weight * 0.453592;

            System.out.printf("The new weight in kgs is: %.2f", newWeight);
        } else if(choice == 2){
            System.out.print("Enter the weight in kgs: ");
            weight = scanner.nextDouble();
            newWeight = weight * 2.20462;
            System.out.printf("The new weight in lbs is: %.2f", newWeight);

        }else{

            System.out.println("Enter a valid number between 1 and 2");

        }








        scanner.close();
    }
}
