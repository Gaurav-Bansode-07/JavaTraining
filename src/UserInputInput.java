import java.util.Arrays;
import java.util.Scanner;

public class UserInputInput {

    public static void main(String[] args){
        Scanner scanner  = new Scanner(System.in);
//        String[] testar = {"pixxa","taie", "test"};
        String[] foods;
        int size;

        System.out.print("What number of food do you want: ");
        size = scanner.nextInt();
        scanner.nextLine();

        foods = new String[size];



        for(int i=0; i<foods.length; i++){
                System.out.print("Enter the Food: ");
                foods[i] = scanner.nextLine();

        }
        scanner.close();

        for(String food: foods){

            System.out.println(food);
        }

//        System.out.println(foods.length);
    }
}
