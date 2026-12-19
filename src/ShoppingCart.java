import java.util.Scanner;

public class ShoppingCart {

    public static void main(String[] args){
        // SHOPPING CART PROGRAM

        Scanner scanner = new Scanner(System.in);

        String item;
        double price;
        int quantitiy;
        char currency = '$' ;
        double total;

        System.out.print("What item would you like to buy: ");
        item = scanner.nextLine();

        System.out.println(item);


        System.out.print("What is the prize for each: ");
        price = scanner.nextDouble();

        System.out.println(price);

        System.out.print("How many would you like: ");
        quantitiy = scanner.nextInt();
        System.out.println(quantitiy);

        total = price * quantitiy;

//        System.out.print(total);

        System.out.println("\n You have brought " +  quantitiy  + " " + item + "'s"  );
        System.out.println("\n Your total is " +  total);
        scanner.close();

    }

}
