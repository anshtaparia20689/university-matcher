package model;

import java.util.List;

public class University {

    /*
     * REQUIRES: name and location have non-zero length
     * EFFECTS: Creates a university with the given name and location.
     */
    public University(String name, String location) {

    }


     // REQUIRES: courseName has a non-zero length
     // MODIFIES: this
     // EFFECTS: Adds a new course with the given name to the university.
    public void addCourse(String courseName) {
        // stub

    }

    // REQUIRES: newAdmissionRate has to be > 0 
    // MODIFIES: this 
    // EFFECTS: changes the admission rate of a university 
    public void changeAdmissionRate(double newAdmissionRate) {
        // stub
        
    }

    // EFFECTS: goes through list of program and checks
    // if there is a valid program based on the given programName 
    public boolean isThereProgram(String programName) {
        return false; 
    }

    public String getName() {
        return null; 
    }

    public String getLocation() {
        return null; 
    }

    public List<Program> getPrograms() {
        return null;

    }







}
