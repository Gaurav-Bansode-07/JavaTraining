public class TwoDimArray {

    public static void main(String[] args){

//        String[] fruits = {"apple","mango","banana",};
//        String[] vegetables = {"carrot","beans","onion","potato"};
//        String[] meat = {"pork","chicken","mutton"};


        String[][] groceris = {{"apple","mango","banana",},
                {"carrot","beans","onion","potato"},
                {"pork","chicken","mutton"}};

        groceris[2][1]="fish";

        for(String[] grocery: groceris){
           for(String food: grocery){
               System.out.print(food + " ");

           }
            System.out.println();
        }




    }


}
