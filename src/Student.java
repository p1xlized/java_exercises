import java.util.ArrayList;
import java.util.List;

public class Student extends Member {
    final double gpa;
    final List<Course> enrolledCourses; // all of enrolled courses

    public Student(String name, int age, double gpa) {
        super(name, age);
        this.gpa = gpa;
        this.enrolledCourses = new ArrayList<>();
    }

    // getter for gpa
    public double getGpa() { return gpa; }

    // Enrollment logic
    public void enrollToCourse(Course course) {
        if (!enrolledCourses.contains(course)) {
            enrolledCourses.add(course);
        }
    }

    // returns all of the enlisted courses
    public List<Course> getEnrolledCourses() {
        return enrolledCourses;
    }

    // prints Enrolled Classes
    public void printEnrolledCourses() {
        if (enrolledCourses.isEmpty()) {
            System.out.println("   (No courses enrolled)");
        } else {
            for (Course c : enrolledCourses) {
                System.out.println("   - " + c.getCourseName());
            }
        }
    }
}