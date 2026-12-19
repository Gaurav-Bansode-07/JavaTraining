public class TerneryOperator {
    public static void main(String[] args){
        int score = 75;

        String passOrFail  =    (score>=60) ? "Pass" : "Fail";
        System.out.println(passOrFail);

        int number = 5;

        String evenOrOdd = (number % 2==0) ? "Even" :  "Odd";
        System.out.println(evenOrOdd);

        int hours = 12;

        String timeOfDay = (hours>12) ? "Pm" : "Am";
        System.out.println(timeOfDay);


        double income= 30000;

        double taxRate  = (income >= 40000) ? 0.25 : 0.15;

        System.out.println(taxRate);


    }
}
