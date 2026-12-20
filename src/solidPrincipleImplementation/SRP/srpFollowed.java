package solidPrincipleImplementation.SRP;

import java.util.ArrayList;
import java.util.List;

class Students {
    String name;
    int marks;

    Students(String name, int marks){
        this.name=name;
        this.marks=marks;
    }
}

class StudentImpls {
    private List<Students> students=new ArrayList<>();

    // To add Student
    void addStudent(Students s){
        students.add(s);
        System.out.println("New student is added ");
    }

    // To get Student
    void  getStudents(){
        for (Students s:students) {
            System.out.println("Student name is " +s.name + " and marks is "+ s.marks );
        }
    }



}
class studentInDb{
    void save(Students students){
                System.out.println(
                        "Student " + students.name + " saved to database"
                );
    }
}
public class srpFollowed {
    public static void main(String[] args) {
        Students s1=new Students("Ram",89);
        Students s2=new Students("geeta",90);
       StudentImpls s=new StudentImpls();

       s.addStudent(s1);
       s.addStudent(s2);

       s.getStudents();

       studentInDb st=new studentInDb();
       st.save(s1);
       st.save(s2);
    }
}
