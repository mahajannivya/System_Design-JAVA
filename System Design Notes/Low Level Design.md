# Low Level Design #
LLD focuses on the internal structure of the objects, their relationships, methods and classes. It describes how each component will be implemented on the code.

* Example: * In the Student Marks System , the LLD will be literal code like 
class Student {
    int id;
    String name;
    String email;

    void displayDetails() {
        System.out.println(name + " " + email);
    }
}

class StudentService {
    void registerStudent(Student student) {
        System.out.println("Student registered");
    }
}

