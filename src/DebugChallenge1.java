public class DebugChallenge1 {

    public static void main(String[] args) {

        int[] marks = {80, 60, 91, 50, 71};
        int total = 0;
        int passed = 0;

        for (int i = 0; i < marks.length; i++) {

            total += marks[i];

            if (marks[i] > 60) {
                passed++;
            }
        }

        double average = (double) total / marks.length;

        System.out.println("Total marks: " + total);
        System.out.println("Average marks: " + average);
        System.out.println("Passed students: " + passed);
    }
}