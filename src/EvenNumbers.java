

public class EvenNumbers {
        public static void main(String args[]){

            int number = 0;
            for(number=1; number<=20; number++){

                EvenNumbers checkevenobj = new EvenNumbers();
                if(checkevenobj.checkeven(number)){
                    System.out.println(number);
                }

            }

        }
        public boolean checkeven(int number){

            return number % 2==0;
        }
    }
