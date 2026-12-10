public class TwoSum {

    public static void main(String[] args){
        int[] numbers = {3, 3};
        int target = 6;


        for(int i = 0; i < numbers.length; i++){
            int num1 = numbers[i];
            for (int j = i + 1; j< numbers.length; j++) {
                int num2 = numbers[j];
                if (num1 + num2 == target) {
                    System.out.println("Pair: " + num1 + ", " + num2);
                    System.out.println("Indexes: " + i + ", " + j);
                }
            }
        }
    }
}
