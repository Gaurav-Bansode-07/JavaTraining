import java.util.Scanner;

public class CountVowels {
    public static void main(String[] args){
    Scanner input = new Scanner(System.in);

    System.out.println("Please enter a String.");

    String entered = input.next();

    CountVowels count = new CountVowels();
    int countres = count.countVow(entered);

    System.out.println(countres);

    }
    public int countVow(String entered){
        int count = 0;
        for(int i=0; i < entered.length(); i++ ){
            char ch = entered.charAt(i);
            ch = Character.toUpperCase(ch);
            if(ch=='A' ||  ch=='E' || ch=='I' || ch=='O' || ch=='U'){
                count++;
            }
        }
        return count;
    }
}

