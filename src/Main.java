public class Main {

    public static void main(String[] args) {

        // Calling static method
        Calculator.multiply();

        // Creating object
        Calculator calculator = new Calculator();

        // Calling non-static method
        calculator.divide();
    }
}