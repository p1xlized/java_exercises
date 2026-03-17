import java.util.Arrays;
import java.util.List;

public class School {
    // School act liek a repository/ database of our classes instances
    List<Course> avaliableCourses;
    List<Teacher> stuffMember;
    List<Student> students;

    public School(List<Course> avaliableCourses, List<Teacher> stuff_member, List<Student> students) {
        this.avaliableCourses = avaliableCourses;
        this.stuffMember = stuff_member;
        this.students = students;
    }

    // generate test values
    public void testValues() {
        //Create Teacher
        Teacher alex = new Teacher("Alex Paduret", 24, 2600.5, "Informatics");
        Teacher saad = new Teacher("Saad Butt", 28, 3000.0, "Informatics");
        Teacher maria = new Teacher("Maria Garcia", 28, 3000.0, "Physics");
        Teacher satar = new Teacher("Satar Batar", 35, 3200.0, "Linguistics");
        Teacher elena = new Teacher("Elena Virtanen", 42, 4500.0, "Mathematics");
        Teacher marcus = new Teacher("Marcus Thorne", 30, 3100.0, "Biology");
        Teacher sarah = new Teacher("Sarah Jenkins", 29, 2800.0, "Academic English");
        Teacher viktor = new Teacher("Viktor Sokolov", 50, 5000.0, "Mathematics");
        Teacher aria = new Teacher("Aria Chen", 27, 2900.0, "Fine Arts");
        Teacher liam = new Teacher("Liam O'Connor", 33, 3400.0, "History");
        // Add to the list of all teacher in School class
        this.stuffMember.addAll(Arrays.asList(
                alex, saad, maria, satar, elena, marcus, sarah, viktor, aria, liam
        ));
        //Create Students
        Student s1 = new Student("Alex Paduret", 24, 3.8);
        Student s2 = new Student("Saad Butt", 22, 3.5);
        Student s3 = new Student("Maria Garcia", 21, 3.9);
        Student s4 = new Student("Satar Batar", 23, 2.8);
        Student s5 = new Student("Elena Virtanen", 20, 4.0);
        Student s6 = new Student("Marcus Thorne", 25, 3.2);
        Student s7 = new Student("Sarah Jenkins", 22, 3.7);
        Student s8 = new Student("Viktor Sokolov", 24, 2.9);
        Student s9 = new Student("Aria Chen", 21, 3.6);
        Student s10 = new Student("Liam O'Connor", 23, 3.1);

        // Add to the list of all students in School class
        this.students.addAll(Arrays.asList(
                s1, s2, s3, s4, s5, s6, s7, s8, s9, s10
        ));

        // Create Course
        Course cs101 = new Course("Introduction to Java");
        Course math = new Course("Advanced Calculus");
        Course phys = new Course("Quantum Physics");
        Course eng = new Course("Academic English");
        Course bio = new Course("General Biology");
        Course dmath = new Course("Discrete Mathematics");
        Course hist = new Course("European History");
        Course art = new Course("Digital Illustration");
        Course arch = new Course("System Architecture");
        Course ling = new Course("Linguistic Patterns");

        //  Assign Teachers to courses
        cs101.assignTeacher(alex.id);
        math.assignTeacher(elena.id);
        phys.assignTeacher(maria.id);
        eng.assignTeacher(sarah.id);
        bio.assignTeacher(marcus.id);
        dmath.assignTeacher(viktor.id);
        hist.assignTeacher(liam.id);
        art.assignTeacher(aria.id);
        arch.assignTeacher(saad.id);
        ling.assignTeacher(satar.id);

        // Add to the list of all courses in School class
        this.avaliableCourses.addAll(Arrays.asList(
                cs101, math, phys, eng, bio, dmath, hist, art, arch, ling
        ));

        System.out.println("LOG: School system initialized with 10 teachers and 10 linked courses.");
    }
    public void listAllCourses() {
        System.out.println("\n--- [ COURSE_INDEX ] ---");
        for (Course course : avaliableCourses) {
            // Using the displayInfo method we created earlier for a clean look
            course.displayInfo();
        }
        System.out.println("------------------------");
    }

    /**
     * Iterates through staff members and prints their professional profile.
     */
    public void listAllTeachers() {
        System.out.println("\n--- [ STAFF_DIRECTORY ] ---");
        for (Teacher teacher : stuffMember) {
            System.out.println("ID: " + teacher.id + " | Name: " + teacher.getFull_name() + " | Department: " + teacher.getDepartment());
        }
        System.out.println("---------------------------");
    }
    /**
     * Iterates through the student roster and prints their academic status.
     */
    public void listAllStudents() {
        System.out.println("\n--- [ STUDENT_ROSTER ] ---");
        if (students.isEmpty()) {
            System.out.println("NO_STUDENTS_ENROLLED");
        } else {
            for (Student student : students) {
                // Assuming your Student class has these getters
                System.out.printf("ID: %-15s | Name: %-15s | Age: %d | GPA: %.2f%n",
                        student.id,
                        student.getFull_name(),
                        student.getAge(),
                        student.getGpa());
                        student.getEnrolledCourses();
            }
        }
        System.out.println("--------------------------");
    }
    /**
     * Searches for a student in the roster by their generated ID.
     */
    public Student findStudentById(String id) {
        for (Student s : students) {
            if (s.id.equalsIgnoreCase(id)) {
                return s;
            }
        }
        return null; // Return null if not found
    }

    /**
     * Searches for a teacher in the staff directory by their ID.
     */
    public Teacher findTeacherById(String id) {
        for (Teacher t : stuffMember) {
            if (t.id.equalsIgnoreCase(id)) {
                return t;
            }
        }
        return null;
    }

    /**
     * Searches for a course by its name.
     */
    public Course findCourseByName(String name) {
        for (Course c : avaliableCourses) {
            if (c.getCourseName().equalsIgnoreCase(name)) {
                return c;
            }
        }
        return null;
    }
}

