public class Course {
    private String courseName;
    private String assignedTeacher;

    // constructor
    public Course(String courseName) {
        this.courseName = courseName;
        this.assignedTeacher = "0";
    }
    // assign teacher
    public void assignTeacher(String teacher) {
        this.assignedTeacher = teacher;
        System.out.println("LOG: " + teacher + " has been assigned to " + this.courseName);
    }
    // getter
    public String getCourseName(){
        return this.courseName;
    }
    // print course data
    public void displayInfo() {
        System.out.println("[" + courseName + "] Teacher: " + assignedTeacher);
    }


}