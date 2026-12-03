import java.util.Scanner;

public class BMICalculator {


    public static void main(String[]args){

        double result;
        String message;

        BMICalculator obj = new BMICalculator();
         double[] inputval =obj.BmiInputValues();

        double height = inputval[0];
        double weight = inputval[1];

        if (!obj.isValidInput(height, weight)) {
            System.out.println("Invalid height or weight.");
            return;
        }

        result = obj.BmiCalculate(inputval);

        System.out.printf("Your BMI index is %.2f%n" ,  result);

        message = obj.getBMICategory(result);
        System.out.println("Your BMI category is " +  message);

    }

    public double[] BmiInputValues(){

        Scanner input = new Scanner(System.in);

        System.out.println("Enter your height in centimeters");

        double height = input.nextDouble();
        height = height / 100;

        System.out.println("Enter your weight");
        double weight = input.nextDouble();
        input.close();
        return new double[]{height, weight};

    }

    public double BmiCalculate(double[] inputval){
        double height = inputval[0];
        double weight = inputval[1];
        return weight / (height * height);
    }

    public String getBMICategory(double result){
        String message;

        if(result<18.5){
             message = "you are Underweight";
        } else if (result<25) {
             message = "you are Normal";
        }else if (result<30) {
             message = "you are Overweight";
        }else{
             message = "Obese";
        }

        return message;
    }

    public boolean isValidInput(double height, double weight) {
        if (height <= 0 || weight <= 0) {
            return false;
        }

        return true;
    }
}
