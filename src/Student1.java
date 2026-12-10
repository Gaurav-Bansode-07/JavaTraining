import java.util.ArrayList;
import java.util.List;

public class Student1 {

    private String name;
    private List<String> subjects = new ArrayList<>();

    public Student1(String name){
        this.name = name;

    }

    public void addSubject(String subject){
        subjects.add(subject);
    }

    public void displayDetails(){
        System.out.println("Student : " + name);

        System.out.println("Subjects : ");
        for(String obj : subjects){
            System.out.println(obj);
        }



    }

}
