package persistence;

import model.University;
import model.StudentList;
import model.Program;
import model.Course;
import model.Extracurricular;
import model.Student;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.*;
import java.util.List;

// Represents a writer that writes JSON representation of university and student list to a file
public class JsonWriter {
    private static final int TAB = 4; // Number of spaces for indentation in the JSON file
    private PrintWriter writer; // Writer used to write to the file
    private String destination; // The destination file path

    // EFFECTS: constructs writer to write to the specified destination file
    public JsonWriter(String destination) {
        // stub
    }

    // MODIFIES: this
    // EFFECTS: opens the writer; throws FileNotFoundException if the destination file cannot be opened for writing
    public void open() throws FileNotFoundException {
        // stub
    }

    // MODIFIES: this
    // EFFECTS: writes JSON representation of the entire application state to the file
    public void writeAppState(StudentList studentList, List<University> universities) {
        // stub
    }

    // EFFECTS: converts student list to a JSON array and returns it
    private JSONArray studentListToJson(StudentList studentList) {
        // stub
        return new JSONArray();
    }

    // EFFECTS: converts all university programs into a JSON array and returns it
    public JSONArray programsToJson(List<University> universities) {
        // stub
        return new JSONArray();
    }

    // EFFECTS: returns all courses in the student list as a JSON array
    public JSONArray coursesToJson(StudentList studentList) {
        // stub
        return new JSONArray();
    }

    // EFFECTS: returns all extracurriculars in the student list as a JSON array
    public JSONArray extracurricularsToJson(StudentList studentList) {
        // stub
        return new JSONArray();
    }

    // EFFECTS: returns universities as a JSON array
    public JSONArray universitiesToJson(List<University> universities) {
        // stub
        return new JSONArray();
    }

    // MODIFIES: this
    // EFFECTS: closes the writer
    public void close() {
        // stub
    }

    // MODIFIES: this
    // EFFECTS: writes JSON data to the file
    private void saveToFile(String json) {
        // stub
    }
}
