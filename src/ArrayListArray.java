import java.util.ArrayList;

public class ArrayListArray {

    public static void main(String[] args){

        int[] array = {10, 20, 30};

        System.out.println("The size of the array is " + array.length);

        array[1] = 25;

        for(int i=0;  i<array.length;  i++){
            System.out.println("Output of the array items " + array[i]);
        }


        ArrayList<Integer> test = new ArrayList<>();
        test.add(10);
        test.add(20);
        test.add(30);

        test.set(1, 25);

        System.out.println("The size of the array list is " +  test.size());

        for(int i= 0; i< test.size(); i++){
            System.out.println(test.get(i));
        }

    }


}
