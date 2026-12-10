import java.util.ArrayList;



public class ArrayList2 {

    public static void main(String[] args){


        ArrayList<Object> a = new ArrayList<>();

        a.add(100);
        a.add("Java");
        a.add(25.5);
        a.add(true);


//        for(int i=0; i< a.size(); i++){
//            if(a.get(i) instanceof Integer){
//                System.out.println("Integer " + a.get(i));
//            }else if(a.get(i) instanceof String){
//                System.out.println("String " + a.get(i));
//
//            }else if(a.get(i) instanceof Double){
//                System.out.println("Double " + a.get(i));
//            }else{
//                System.out.println( a.get(i));
//            }
//        }

        for(Object enc : a){
            if(enc instanceof Integer){
                System.out.println("Integer " + enc);
            }else if(enc instanceof String){
                System.out.println("String " + enc);

            }else if(enc instanceof Double){
                System.out.println("Double " + enc);
            }else if(enc instanceof Boolean){
                System.out.println("Boolean " + enc);
            } else{
                System.out.println( enc);
            }
        }





    }
}
