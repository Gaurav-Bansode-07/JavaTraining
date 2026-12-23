import java.util.Scanner;

public class ArraySearch {


    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        boolean isExit=false;

        while(!isExit){
            boolean isFound= false;



            System.out.print("Enter which array you want to Search (1 for numbers, 2 for fruits): ");
            int choice =scanner.nextInt();
            scanner.nextLine();





            int[] numbers = {1,34,343,4343,4,34,34,3,43,4};
            String[] fruits ={"apple", "orange", "banana"};

            if(choice==1){

                System.out.print("Enter the target number you want to search: ");
                int target = scanner.nextInt();
                scanner.nextLine();



                for(int i=0; i<numbers.length; i++){
                    if(target == numbers[i]){
                        System.out.println("Element Found at index: " + numbers[i]);
                        isFound= true;
                        break;
                    }

                }
            }else{


                System.out.print("Enter the target fruit you want to search: ");
                String target = scanner.nextLine();

                for(int i=0; i<fruits.length; i++){
                    if((fruits[i].equals(target))){
                        System.out.println("Element Found at index: " + i);
                        isFound= true;
                        break;
                    }
                }





            }






            if(!isFound){
                System.out.println("Element not found in the array");
            }

            System.out.print("Do you want to exit the program ( 1 for continue, 2 for exit): ");
            int exit= scanner.nextInt();

            if(exit==2){
                isExit=true;
            }
        }


        scanner.close();
    }
}
