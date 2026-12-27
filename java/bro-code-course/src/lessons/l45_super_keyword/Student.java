package lessons.l45_super_keyword;

public class Student extends Person{

    double gpa;

    Student(String first, String last, double gpa){
        super(first, last);
        this.gpa = gpa;
    }

    void showGPA(){
        System.out.println(this.first + "'s gps is: " + this.gpa);
    }
}
