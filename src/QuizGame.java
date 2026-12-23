import java.util.Scanner;

public class QuizGame {

    public static void main(String[] args){

        // Java Quiz Game


        // Questions array

        String[] questions={"What is the main function of a router?",
                "Which part of the computer is considered the brain?",
                "What year was facebook launched?",
                "Who is known as the father of Computers?",
                "What was the first programming language?"};

        //  options 2d array

        String[][] options = {
                {"1. Storing files " ,"2. Encrypting data","3. Directing Internet traffic", "4. Manage Passwords"},
                {"1. CPU ","2. Hard drive", "3. Ram ","4. Gpu"},
                {"1. 2000 ","2. 2004 ", "3. 2006", "4. 2008"},
                {"1. Steve j ","2. Bill Gates", "3. Alan Turing", "4. Charles"},
                {"1. Cobol ","2. C", "3. Fortran", "4. Assembly"}

                };

        int[] answers={3,1,2, 4,3};
        int score=0;
        int guess;

        Scanner scanner = new Scanner(System.in);

        System.out.println("*********************************");
        System.out.println("Welcome to the Java Quiz game: ");
        System.out.println("*********************************");

        for(int i=0; i<questions.length;i++){
            System.out.println(questions[i]);
            for(String option: options[i]){
                System.out.println(option);
            }

            System.out.print("Enter your guess: ");
            guess = scanner.nextInt();

            if(guess==answers[i]){
                System.out.println("Correct!");
                score++;
            }else{
                System.out.println("Wrong!");
            }

        }

        // Dec var

        // welcome message

        // questions loop

        //options

        //get user guess

        // check the guess

        // final score display


        System.out.println("Your final socre " + score + "out of " + questions.length);




        scanner.close();
    }
}
