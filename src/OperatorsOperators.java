import java.util.Scanner;

public class OperatorsOperators {

    public static void main(String[] args){

//        double temp = 35;
//        boolean isSunny = false;
//        if (temp<=30 && temp>=0 && isSunny){
//            System.out.println("The wheater is Good.");
//            System.out.println("It is sunny outside");
//        } else if (temp<=30 && temp>=0 && !isSunny) {
//            System.out.println("It is cloudy outside");
//        } else if (temp>30 || temp <0) {
//            System.out.println("The wether is bad");
//        }

        Scanner scanner = new Scanner(System.in);

        //username must be between 4 to 12 char
        //username must not contain spaces or _

        String username;

        System.out.print("Enter your new Username: ");
        username = scanner.nextLine();

        if (username.length()<4 || username.length()>12){
            System.out.println("Username must be between 4 to 12 char");
        }else if(username.contains(" ") || username.contains("_") ){
            System.out.println("Username cannot contain spaces or underscores");
        }

        else{
            System.out.println("Welcome " + username);
        }


        scanner.close();

    }
}
