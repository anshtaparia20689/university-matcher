package persistence;

import model.University;
import model.Program;
import model.StudentList;
import model.Student;
import model.Course;
import model.Extracurricular;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.json.*;

// Represents a reader that reads university and student data from a JSON file
public class JsonReader {
    private String source; // The source file path

    // EFFECTS: constructs a reader to read from the specified source file
    public JsonReader(String source) {
        // stub
    }

    // EFFECTS: reads the entire application state from the file and returns it as a JSONObject
    public JSONObject readAppState() throws IOException {
        // stub
        return new JSONObject();
    }

    // EFFECTS: reads the student list from the file and returns it
    public StudentList readStudentList(JSONObject jsonObject) {
        // stub
        return new StudentList();
    }

    // EFFECTS: reads universities from the file and returns a list of University objects
    public List<University> readUniversities(JSONObject jsonObject) {
        // stub
        return new ArrayList<>();
    }

    // EFFECTS: reads the source file as a string and returns it
    private String readFile(String source) throws IOException {
        // stub
        return "";
    }

    // EFFECTS: parses a university from a JSON object and returns it
    private University parseUniversity(JSONObject jsonObject) {
        // stub
        return new University("", "");
    }

    // EFFECTS: parses programs from a JSON object and adds them to the university
    private void addPrograms(University university, JSONObject jsonObject) {
        // stub
    }

    // EFFECTS: parses a program from a JSON object and adds it to the university
    private void addProgram(University university, JSONObject jsonObject) {
        // stub
    }

    // EFFECTS: parses and adds required courses to a program
    private void addCoursesToProgram(Program program, JSONObject jsonObject) {
        // stub
    }

    // EFFECTS: parses students from a JSON object and adds them to the student list
    private void addStudents(StudentList studentList, JSONObject jsonObject) {
        // stub
    }

    // EFFECTS: parses a student from JSON and adds it to the student list
    private void addStudent(StudentList studentList, JSONObject jsonObject) {
        // stub
    }

    // EFFECTS: parses and adds universities to a student
    private void addUniversitiesToStudent(Student student, JSONObject jsonObject) {
        // stub
    }

    // EFFECTS: parses and adds courses to a student
    private void addCoursesToStudent(Student student, JSONObject jsonObject) {
        // stub
    }

    // EFFECTS: parses and adds extracurriculars to a student
    private void addExtracurricularsToStudent(Student student, JSONObject jsonObject) {
        // stub
    }
}
