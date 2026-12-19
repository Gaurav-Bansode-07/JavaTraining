import  java.util.Scanner;

 class StringStrings {

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your email: ");
        String email1;
        String domain1;






        String name = "Gaurav B";

        int length = name.length();

        char letter = name.charAt(2);

        email1= scanner.nextLine();

        if(email1.contains("@")){


            int index = name.indexOf("u");

            int lastIndex = name.lastIndexOf("a");

            String domain = email1.substring( email1.lastIndexOf("@") + 1);
            String username = email1.substring(0, email1.indexOf("@") );
            System.out.println(letter);
            System.out.println(index);
            System.out.println(lastIndex);
            System.out.println( name.isEmpty());
            System.out.println(username);
            System.out.println(domain);


        }else{
            System.out.println("Emails mush contain @");
        }





        scanner.close();
    }
}
