
public class NumberChecker {

public static void main(String[] args){
    boolean actualres = NumberChecker.isEven(17);
    if(actualres){
        System.out.println("true");
    }else{
        System.out.println("false");
    }
}

public static boolean isEven(int number){
    boolean result;
    result  = number % 2 == 0;
    return result;
}

}
