package model;

<<<<<<< HEAD
=======
import java.util.ArrayList;
>>>>>>> a3bdff1 (Added Tests for Student Class)
import java.util.List;

public class Program {

    private String programName; 
    private University university; 
    private double grade; 
    private String activityType; 
<<<<<<< HEAD
    private String courseRequirement; 
=======
    private List<Course> courseRequirement; 
>>>>>>> a3bdff1 (Added Tests for Student Class)

    /* 
     * REQUIRES: programName has a non-zero length, university is not null
     * EFFECTS: Creates a program with the given name associated with the specified university.
    */

    public Program(String programName, University university) {
        this.programName = programName; 
        this.university = university; 
        this.grade = 0.0;
<<<<<<< HEAD
=======
        this.courseRequirement = new ArrayList<Course>();
>>>>>>> a3bdff1 (Added Tests for Student Class)
        
    }

    // REQUIRES: grade > 0
    // MODIFIES: this
    // EFFECTS: Sets the admission requirements for the program. 
     public void setRequirements(double grade) {
        this.grade = grade;

     }

    // REQUIRES: a valid program type
    // MODIFIES: this
    // EFFECTS: Sets the extracurricular requirements for the program.
     public void setExtracurricularRequirement(String type) {
        this.activityType = type; 
     }


     // MODIFIES: this
     // EFFECTS: adds to a list of courses that is needed to enter the program. 
<<<<<<< HEAD
     public void setCourseRequirements(String subject) {
        this.courseRequirement = subject; 
=======
     public boolean setCourseRequirements(String subject) {
        Course newCourse = new Course(subject); 
        if (!(courseRequirement.contains(newCourse))) {
            courseRequirement.add(newCourse); 
            return true; 
        }
        return false; 
>>>>>>> a3bdff1 (Added Tests for Student Class)
     }

    public String getName() {
        return programName; 
    }

    public double getRequiredGrade() {
        return grade; 
    }

    public University getUniversity() {
        return university; 
    }

    public String getRequiredCourse() {
        return activityType; 
    }

<<<<<<< HEAD
    public String getCourseRequirement() {
        return courseRequirement;
=======
    public List<Course> getRequiredCourses() {
        return new ArrayList<>(courseRequirement);  
>>>>>>> a3bdff1 (Added Tests for Student Class)
    }

}
