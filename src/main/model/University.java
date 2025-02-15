package model;

import java.util.ArrayList;
import java.util.List;

public class University {

    private String name; //name of the university
    private String location; // location of the university
    private double AdmissionRate; // how selective is the university
    private List<Program> listofPrograms; //has the list of programs that the university holds.



    /*
     * REQUIRES: name and location have non-zero length
     * EFFECTS: Creates a university with the given name and location.
     */
    public University(String name, String location) {
        this.name = name; 
        this.location = location;
        this.AdmissionRate = 0.0; 
        listofPrograms = new ArrayList<Program>(); 

    }


     // REQUIRES: courseName has a non-zero length
     // MODIFIES: this
     // EFFECTS: Adds a new course with the given name to the university. 
     // Has to be unique.
<<<<<<< HEAD
    public boolean addProgram(String programName) {
        for (Program program : listofPrograms) {
            if (!(program.getName().equals(programName))) {
                University university = new University(this.name, this.location);
                Program newProgram = new Program(programName, university);
                listofPrograms.add(newProgram);
                return true; 
            }
        }
        return false; 
        

    }
=======
     public boolean addProgram(String programName) {
        for (Program program : listofPrograms) {
            if (program.getName().equals(programName)) {
                return false; 
            }
        }
    
        Program newProgram = new Program(programName, this);
        listofPrograms.add(newProgram);
        return true;
    }
    
>>>>>>> a3bdff1 (Added Tests for Student Class)

    // REQUIRES: newAdmissionRate has to be > 0 
    // MODIFIES: this 
    // EFFECTS: changes the admission rate of a university 
    public void changeAdmissionRate(double newAdmissionRate) {
        this.AdmissionRate = newAdmissionRate; 
        
    }

    // EFFECTS: goes through list of program and checks
    // if there is a valid program based on the given programName 
    public boolean isThereProgram(String programName) {
        for (Program program : listofPrograms) {
            if (program.getName().equals(programName)) {
                return true; 
            }
        }
        return false;  
    }

    public String getName() {
        return name; 
    }

    public String getLocation() {
        return location;  
    }

    public List<Program> getPrograms() {
        return new ArrayList<>(listofPrograms);

    }

    public double getAdmissionRate() {
        return AdmissionRate;
    }







}
