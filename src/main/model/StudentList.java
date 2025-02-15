package model;

import java.util.ArrayList;
import java.util.List;

public class StudentList {
    private List<Student> listofStudent; // List of Students

    // EFFECTS: Creates an empty StudentList
    public StudentList() {
        listofStudent = new ArrayList<>();
    }

    // REQUIRES: studentName is a non-empty string
    // MODIFIES: this
    // EFFECTS: Adds a student with the given name to the list if they are not already present
    //          and returns true. Returns false if the student already exists.
    public boolean addStudent(String studentName) {
        for (Student student : listofStudent) {
            if (student.getName().equals(studentName)) {
                return false;
            }
        }
        Student newStudent = new Student(studentName);
        listofStudent.add(newStudent);
        return true;
    }
    

    // REQUIRES: studentName is a non-empty string
    // MODIFIES: this
    // EFFECTS: Removes the student with the given name from the list if they exist
    //          and returns true. Returns false if the student is not in the list.
    public boolean removeStudent(String studentName) {
        for (Student student : listofStudent) {
            if (student.getName().equals(studentName)) {
                listofStudent.remove(student);
                return true;
            }
        }
        return false;
    }

    // EFFECTS: Returns the Student object with the given name if found in the list,
    //          otherwise returns null.
    public Student findStudentByName(String studentName) {
        for (Student student : listofStudent) {
            if (student.getName().equals(studentName)) {
                return student;
            }
        }
        return null;
    }

    // EFFECTS: Returns a list of students who meet the requirements for the given program.
    //          Returns an empty list if no students match.
    public List<Student> getStudentsMeetingProgramRequirements(Program program) {
        if (program == null) {
            return new ArrayList<>();
        }
    
        List<Student> potentialStudents = new ArrayList<>();
    
        for (Student student : listofStudent) {
            if (student.meetsProgramRequirements(program)) {
                potentialStudents.add(student);
            }
        }
        
        return potentialStudents;
    }

    public List<Student> getStudentList() {
        return new ArrayList<>(listofStudent);
    }

}

