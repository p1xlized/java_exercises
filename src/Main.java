import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // create school class Instance
        School mySchool = new School(new ArrayList<>(), new ArrayList<>(), new ArrayList<>());
        mySchool.testValues();
        // Scanner
        Scanner scanner = new Scanner(System.in);
        boolean run = true;

        System.out.println("==========================================");
        System.out.println("   SCHOOL MANAGEMENT SYSTEM - TERMINAL    ");
        System.out.println("==========================================");
        // App loop
        while (run) {
            System.out.println("\n--- MAIN MENU ---");
            System.out.println("1. List All Students");
            System.out.println("2. List All Courses");
            System.out.println("3. Enroll Student in Course");
            System.out.println("4. Show Student's Courses");
            System.out.println("0. Exit");
            System.out.print("Selection > ");

            // Input Validation: Check if user actually entered a number
            if (!scanner.hasNextInt()) {
                System.out.println(">> FEEDBACK: Invalid input. Please enter a number (0-4).");
                scanner.nextLine();
                continue;
            }

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                // list all students
                case 1: {
                    mySchool.listAllStudents();
                    System.out.println(">> FEEDBACK: Successfully retrieved student roster.");
                    break;
                }
                // list all courses
                case 2: {
                    mySchool.listAllCourses();
                    System.out.println(">> FEEDBACK: Successfully retrieved available courses.");
                    break;
                }
                // enroll
                case 3: {
                    System.out.print("Enter Student ID: ");
                    String sId = scanner.nextLine();
                    System.out.print("Enter Course Name: ");
                    String cName = scanner.nextLine();

                    // Search for the actual objects
                    Student student = mySchool.findStudentById(sId); // find student with the id that we gave it
                    Course course = mySchool.findCourseByName(cName); // find course with the name that we gave it

                    // enrollment logic
                    if (student != null && course != null) {
                        student.enrollToCourse(course);
                        System.out.println(">> SUCCESS: " + student.getFull_name() + " is now in " + course.getCourseName());
                    } else {
                        System.out.println(">> ERROR: Could not find Student ID [" + sId + "] or Course [" + cName + "].");
                    }
                    break;
                }

                case 4: {
                    System.out.print("Enter Student ID: ");
                    String searchId = scanner.nextLine();
                    Student student = mySchool.findStudentById(searchId);

                    if (student != null) {
                        System.out.println(">> Student Found: " + student.getFull_name());

                        // We use the getter that returns a List<Course>
                        java.util.List<Course> results = student.getEnrolledCourses();

                        if (results.isEmpty()) {
                            System.out.println("   (Currently not enrolled in any classes)");
                        } else {
                            System.out.println(">> Enrolled in:");
                            for (Course course : results) {
                                // Calls the getCourseName() from Course.java
                                System.out.println("   - " + course.getCourseName());
                            }
                            System.out.println(">> FEEDBACK: Displaying " + results.size() + " enrolled classes.");
                        }
                    } else {
                        System.out.println(">> ERROR: No student exists with ID: " + searchId);
                    }
                    break;
                }
                // shutdown the app
                case 0: {
                    run = false;
                    System.out.println(">> System shutting down... Goodbye!");
                    break;
                }

                default: {
                    System.out.println(">> ERROR: [" + choice + "] is not a valid option.");
                }
            }
        }
        scanner.close();
    }
}