
public class StringCheck {

    public static void main(String[] args){
        StringCheck cc = new StringCheck();
        String x = cc.Objects();
        String y = cc.Objects();
        System.out.println(x == y);
        System.out.println(x.equals(y));


    }

    public String Objects() {
        return new String("Java");
    }

}
