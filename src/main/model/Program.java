package model;

import java.util.List;

public class Program {

    private String programName; 
    private University university; 
    private double grade; 
    private String activityType; 
    private String courseRequirement; 

    /* 
     * REQUIRES: programName has a non-zero length, university is not null
     * EFFECTS: Creates a program with the given name associated with the specified university.
    */

    public Program(String programName, University university) {
        this.programName = programName; 
        this.university = university; 
        this.grade = 0.0;
        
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
     public void setCourseRequirements(String subject) {
        this.courseRequirement = subject; 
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

    public String getCourseRequirement() {
        return courseRequirement;
    }

}
