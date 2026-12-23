public class VarArgReplacementOfOverloading {
    public static void main(String[] args){


        System.out.println(average(1,2,3));


    }

    public static int average(int... numbers){
        int sum =0;
        if(numbers.length == 0) {
            return 0;
        }

        for(double number: numbers){

            sum += number;
        }

        return sum / numbers.length;
    }
}
