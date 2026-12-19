public class PrintfPrintf {

    public static void main(String[] args){
//        String name = "Spongebob";
//
//        char firstletter = 'S';
//
//        int age = 30;
//
//        double height = 60.5;
//
//        boolean isEmployed = true;
//
//        System.out.printf("Hello %s\n", name);
//        System.out.printf("Your name starts with a %c\n", firstletter);
//        System.out.printf("Your are %d Years old\n", age);
//        System.out.printf("Your are %f cm tall\n", height);
//        System.out.printf("Employed: %b\n", isEmployed);


        double price1 = 9000.99;
        double price2 = 100000.15;
        double price3= -54000.01;


        System.out.printf("%,.2f\n", price1);
        System.out.printf("%,.2f\n", price2);
        System.out.printf("%,.2f\n", price3);
    }
}
