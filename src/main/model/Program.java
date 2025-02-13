package model;

import java.util.List;

public class Program {
    /* 
     * REQUIRES: programName has a non-zero length, university is not null
     * EFFECTS: Creates a program with the given name associated with the specified university.
    */

    public Program(String programName, University university) {
        
    }

    // REQUIRES: grade > 0
    // MODIFIES: this
    // EFFECTS: Sets the admission requirements for the program. 
     public void setRequirements(double grade) {
        // stub

     }

    // REQUIRES: a valid program type
    // MODIFIES: this
    // EFFECTS: Sets the extracurricular requirements for the program.
     public void setExtracurricularRequirement(String type) {
        // stub
     }


     // MODIFIES: this
     // EFFECTS: adds to a list of courses that is needed to enter the program. 
     public void setCourseRequirements(String subject) {
        // stub
     }

    // EFFECTS: Returns the extracurricular score of the given student based on their activities. 
    // One point for generic activity, two points if it matches the program's desired activity
     public int getExtraCurricularScore(Student student) {
        return 0; 
     }

    // EFFECTS: Returns a list of students who meet the programs's admission requirements.
    public List<Student> getPotentialStudents() {
        return null; 
    }

    // REQUIRES: student is not null
    // EFFECTS: Returns true if the given student meets the academic and extracurricular 
    // requirements of the program, false otherwise.
    public boolean meetsProgramRequirements(Student student) {
        return false;
    }

    // REQUIRES: courses should not be null 
    // EFFECTS: returns true if the given student meets the course requirements that is set by
    // the program, false otherwise. 
    public boolean meetsRequiredCourses(Student student) {
        return false; 
    }

    public String getName() {
        return null; 
    }

    public int getRequiredGrade() {
        return 0; 
    }

    public University getUniversityName() {
        return null; 
    }

    public List<Course> getRequiredCourses() {
        return null; 
    }

}
