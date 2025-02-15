package model;

import java.util.List;

public class StudentList {

    // EFFECTS: Creates an empty StudentList
    public StudentList() {
        // stub
    }

    // REQUIRES: studentName is a non-empty string
    // MODIFIES: this
    // EFFECTS: Adds a student with the given name to the list if they are not already present
    //          and returns true. Returns false if the student already exists.
    public boolean addStudent(String studentName) {
        return false; 
    }

    // REQUIRES: studentName is a non-empty string
    // MODIFIES: this
    // EFFECTS: Removes the student with the given name from the list if they exist
    //          and returns true. Returns false if the student is not in the list.
    public boolean removeStudent(String studentName) {
        return false;
    }

    // EFFECTS: Returns the Student object with the given name if found in the list,
    //          otherwise returns null.
    public Student findStudentByName(String studentName) {
        return null;
    }

    // EFFECTS: Returns a list of students who have selected the given program as their program choice.
    //          Returns an empty list if no students match.
    public List<Student> getStudentsWithProgramChoice(String programName) {
        return null;
    }

    // REQUIRES: program is a valid Program object
    // EFFECTS: Returns a list of students who meet the requirements for the given program.
    //          Returns an empty list if no students match.
    public List<Student> getStudentsMeetingProgramRequirements(Program program) {
        return null;
    }
}
