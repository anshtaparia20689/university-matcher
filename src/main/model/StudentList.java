package model;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writable;

// Represents a collection of students, allowing addition, removal, and retrieval 
// of student records.
public class StudentList implements Writable {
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
        EventLog.getInstance().logEvent(new Event("Student " + studentName + "' was added."));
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
                EventLog.getInstance().logEvent(new Event("Student " + studentName + "' was removed"));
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

    public List<Student> getStudentList() {
        return new ArrayList<>(listofStudent);
    }

    // EFFECTS: returns a JsonObject that has a studentList and its attributes 
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("students", studentsToJson());
        return json;
    }

    // EFFECTS: returns students as a JSON array
    private JSONArray studentsToJson() {
        JSONArray jsonArray = new JSONArray();
        for (Student s : listofStudent) {
            jsonArray.put(s.toJson());
        }
        return jsonArray;
    }
    
    // MODIFIES: this
    // EFFECTS: Loads student data from a JSON object
    public void loadFromJson(JSONObject json) {
        listofStudent.clear(); // Clear current list before loading
        JSONArray studentsArray = json.getJSONArray("students");

        for (int i = 0; i < studentsArray.length(); i++) {
            JSONObject studentJson = studentsArray.getJSONObject(i);
            Student student = Student.fromJson(studentJson);
            listofStudent.add(student);
        }
    }
}