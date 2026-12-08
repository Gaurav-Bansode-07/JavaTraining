public class FinallyExample {

    public static void main(String[] args){
        String variable = "hello";

        try{
            int convertstr = Integer.parseInt(variable);
        } catch (NumberFormatException e){
            System.out.println("Invalid number");
        } finally{
            System.out.println("Clean up Completed");
        }


    }
}
