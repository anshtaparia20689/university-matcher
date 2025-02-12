package model;

import java.util.List;

public class Student {

    /*
     * REQUIRES: name has a non-zero length
     * EFFECTS: name of student is set to name;
     *          if grade >= 0 then the student's grade is set to grade,
     *          otherwise the grade is set to zero.
     */

    public Student(String name, double grade) {
        
    }

    // MODIFIES: this 
    // EFFECTS: Adds an extracurricular to a list of extracurricular
    public void addExtraCurricular() {

    }

    // MODIFIES: this
    // EFFECTS: Adds an university with a unique name to a list of universities 
    public void addUniversity() {
        
    }
    // REQUIRES: newGrade > 0.0
    // MODIFIES: this 
    // EFFECTS: Changes the grade of the student 
    public void changeGrade(double newGrade) {
        
    }

    // REQUIRES: newTestScore > 0
    // MODIFIES: this 
    // EFFECTS: Changes the testScore of the student 
    public void changeTestScore(int newTestScore) {
        
    }

    // REQUIRES: validProgram has to be true
    // MODIFIES: this 
    // EFFECTS: sets a program choice 
    public void setProgramChoice(String program) {

    }



    // EFFECTS: ensures that the student meets a requirement of a certain program
    public boolean meetsUniversityRequirements(University university) {
        return false; 

    }

    public String getName() {
        return null; 
    }

    public double getGrade() {
        return 0.0;
    }

    public int getTestScore() {
        return 0; 
    }
    
    public String getLocation() {
        return null; 
    }

    public List<University> getUniversities() {
        return null; 

    }

    public List<Extracurricular> getExtraCurricular() {
        return null; 

    }


     
 }
