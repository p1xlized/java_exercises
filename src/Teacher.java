import java.util.List;

public class Teacher extends Member {
    double salary;
    String Department;
    // List<Course> assignedCourses;
    // constructor
    public Teacher(String full_name, int age, double salary, String department) {
        super(full_name, age);
        this.salary = salary;
        Department = department;
    }
    // getters
    public double getSalary() {
        return salary;
    }

    public String getDepartment() {
        return Department;
    }



}
