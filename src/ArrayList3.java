import java.util.ArrayList;
public class ArrayList3 {

    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(20);
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(20);

        for (int i = numbers.size() - 1; i >= 0; i--) {
//            if (numbers.get(i) == 20) {
//            numbers.remove(i);
//            }
            numbers.removeIf(test -> test == 20);
            //System.out.println(numbers);
        }

        System.out.println("Final solution " + numbers);
    }

}
