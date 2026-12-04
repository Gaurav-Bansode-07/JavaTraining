

public class FizzBuzz {

    public static void main(String[] args){

        int total=30;
        for(int i=1; i<=total; i++){
           int num = i;

           fizzBuzzProgram(num);
        }
    }

    public static void fizzBuzzProgram(int num){
        if(num % 3 == 0  && num % 5 == 0){
            System.out.println(num + " FizzBuzz");
        }else if(num % 3 == 0) {
            System.out.println(num + " Fizz");
        }else if(num % 5 == 0) {
            System.out.println(num + " Buzz");
        }else{
            System.out.println(num);
        }
    }
}
