public class ExceptionHandling {


    public static void main(String[] args){
        String var = "hello";
        try{
            int convert = Integer.parseInt(var);
            System.out.println("Converted number: " + convert);

        } catch (NumberFormatException e) {
            System.out.println("Invalid number");
        }
        System.out.println("Program continues..");
    }
}
