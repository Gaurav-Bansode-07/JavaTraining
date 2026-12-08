import java.util.Scanner;

public class AgeValidator {
    public static void main(String[] args){

        Scanner input = new Scanner(System.in);


        System.out.println("Enter your age: ");
        int age = input.nextInt();

        AgeValidator call = new AgeValidator();

        try{
            call.validateAge(age);
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
    }

    public void validateAge(int age){

            if(age < 18) {
                throw new IllegalArgumentException("You must be 18 or older");
            }else{
                System.out.println("Age is accepted.");
            }

    }
}
