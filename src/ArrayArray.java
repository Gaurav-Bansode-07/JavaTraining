import java.util.Arrays;

public class ArrayArray {

    public static void main(String[] args){
        String[] fruits = {"Apple", "Orange", "Banana", "Coconut"};

        //fruits[1] = "pineapple";

////        int numOffruits= fruits.length;
//            for(int i=0; i < fruits.length; i++){
//                System.out.print(fruits[i] + " ");
//            }
//        Arrays.sort(fruits);
        Arrays.fill(fruits, "Pinaple");

        for(String fruit: fruits){
            System.out.println(fruit);
        }

//        System.out.println(numOffruits);
    }
}
