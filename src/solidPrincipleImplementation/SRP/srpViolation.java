package solidPrincipleImplementation.SRP;

import java.util.ArrayList;
import java.util.List;

      class Student{
        String name;
        int marks;

        Student(String name, int marks){
            this.name=name;
            this.marks=marks;
        }
    }

     class StudentImpl{
     private List<Student> students=new ArrayList<>();

     // To add Student
     void addStudent(Student s){
         students.add(s);
         System.out.println("New student is added ");
     }

     // To get Student
        void  getStudents(){
            for (Student s:students) {
                System.out.println("Student name is " +s.name + " and marks is "+ s.marks );
            }
        }

        //Save to database(violates SRP cause database saving is a different logic)
        void saveToDb(){
            System.out.println("Saved to the database");
        }

    }
public class srpViolation {
    public static void main(String[] args) {
        StudentImpl s=new StudentImpl();

        s.addStudent(new Student("Rahul",89));
        s.addStudent(new Student("naman",39));
        s.addStudent(new Student("ram",78));

        s.getStudents();

        s.saveToDb();


    }
}
