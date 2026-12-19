import java.util.Scanner;
public class MadLibs {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        String adjective1;
        String noun1;
        String adjective2;
        String ver1;
        String adjective3;

        System.out.print("Enter a adjective: ");
        adjective1 = scanner.nextLine();
        System.out.print("Enter a noun: ");
        noun1 = scanner.nextLine();
        System.out.print("Enter a adjective: ");
        adjective2 = scanner.nextLine();
        System.out.print("Enter a verb: ");
        ver1 = scanner.nextLine();
        System.out.print("Enter a adjective: ");
        adjective3 = scanner.nextLine();
        scanner.close();

        System.out.println("I went to a " +  adjective1 +  " zoo.");
        System.out.println("In a exibihit I saw a " + noun1 + ".");
        System.out.println(noun1 + " was " + adjective2 + " and " +  ver1 + "!");
        System.out.println("I was " +  adjective3 + "!");

    }
}
