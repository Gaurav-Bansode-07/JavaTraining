public class PrintNumbers {
   public static void main(String args[]){

       PrintNumbers Testtube = new PrintNumbers();
       Testtube.test();


       rev();

   }
   public void test(){

       int a=1;
       while(a<=10){
           System.out.println(a);
           a++;
       }
   }

    public static void rev(){

        int a=10;
        while(a<=10 && a!=0){
            System.out.println(a);
            a--;
        }
    }
}