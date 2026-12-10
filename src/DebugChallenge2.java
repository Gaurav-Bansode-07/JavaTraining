public class DebugChallenge2 {

    public static void main(String[] args) {

        int[] numbers = {5, 10, 15, 20, 25};

        int evenCount = 0;
        int largest = numbers[0];



        for (int i = 0; i < numbers.length; i++) {

            if (numbers[i] % 2 == 0) {
                evenCount++;
            }

            if (numbers[i] > largest) {
                largest = numbers[i];
            }
        }
        System.out.println("Largest number: " + largest);


        System.out.println("Even numbers: " + evenCount);

    }
}