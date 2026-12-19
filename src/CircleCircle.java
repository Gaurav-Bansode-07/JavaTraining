import  java.util.Scanner;

public class CircleCircle {

    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the radius: ");
        double radius;
        double circumference;
        double area;
        double volume;

        radius = scanner.nextDouble();
        System.out.println(radius);



        circumference = 2 * Math.PI * radius;

        System.out.printf("The circumference is:  %.1fcm\n" , circumference);

        area = Math.PI * Math.pow(radius, 2);
        System.out.printf("The area is:   %.1fcm²\n" , area);

        volume = (4.0 / 3.0) * Math.PI *  Math.pow(radius, 3);
        System.out.printf("The volume is  %.1f³\n" ,  volume);

        scanner.close();
    }
}
