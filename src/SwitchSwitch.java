import java.util.Scanner;

public class SwitchSwitch {

    public  static void main(String[] args){




        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the day of the week: ");
        String day = scanner.nextLine();

        switch (day){
            case "Monday" , "Tuesday" , "Wednesday", "Thusrday", "Firday" -> System.out.println("It is a weekday");
            case "Saterday" , "Sunday" -> System.out.println("It is a Weekends");
            default -> System.out.println(day + "Is not a day");
        }


        scanner.close();
    }
}
