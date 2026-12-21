public class Method {
    public static void main(String[] args){
        int age =14;
        if(ageCheck(age)){
            System.out.println("You may Sign Up!");
        }else{
            System.out.println("You must be 18+ to sign up");
        }

    }

    static void happyBirthday(){
        System.out.println("Happy birthday to you!");
        System.out.println("Happy birthday to you!");

        System.out.println("Happy birthday Dear xyz!");

        System.out.println("Happy birthday to you!");
    }

    static double square(double number){
        return number * number;
    }

    static double cube (double number){
        return number * number * number;
    }

    static String getFullName(String firstName, String lastName){
        return firstName + " " +  lastName;
    }

    static boolean ageCheck(int age){
        if(age>=18){
            return true;
        }else{
            return false;
        }
    }
}
