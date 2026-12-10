public class Student {
    private String name;
    private int marks;
    private int studentid;



        Student(String name, int marks, int studentid){
            this.studentid = studentid;
            this.name =  name;
            setMarks(marks);
        }



    public  void displayDetails(){
        System.out.println("Student ID: " + this.studentid);
        System.out.println("Name: " + this.name);
        System.out.println("Marks: " + this.marks);
    }

    public static String getSchoolname(){
            return "ABC school";
    }

    public int getMarks(){
        return this.marks;
    }
        public void setMarks(int marks){

        if(marks>=0 && marks<=100){
            this.marks = marks;
        }else{
            throw new IllegalArgumentException("Invalid marks");
        }


    }
}
