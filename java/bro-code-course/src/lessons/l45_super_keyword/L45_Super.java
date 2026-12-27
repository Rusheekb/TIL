package lessons.l45_super_keyword;

public class L45_Super{
    public static void main(String[] args) {
        
        Person person = new Person("Tom", "Riddle");
        Student student = new Student("Harry", "Potter", 3.25);
        Employee employee = new Employee("Rubeus", "Hagrid", 50000);

        person.showName();
        student.showName();
        student.showGPA();
        employee.showSalary();

    }
}
