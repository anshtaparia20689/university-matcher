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

// Represents a writer that writes JSON representation of university and student list to file
public class JsonWriter {
    private static final int TAB = 4; // Number of spaces for indentation in the JSON file
    private PrintWriter writer; // The writer used to write to the file
    private String destination; // The destination file path

    // * Code is taken from the sample titeled JsonWriter *
    // EFFECTS: constructs writer to write to destination file
    public JsonWriter(String destination) {
        this.destination = destination;
    }

    // * Code is taken from the sample titeled JsonWriter *
    // MODIFIES: this
    // EFFECTS: opens writer; throws FileNotFoundException if destination file cannot
    // be opened for writing
    public void open() throws FileNotFoundException {
        writer = new PrintWriter(new File(destination));
    }

    // * Code is taken from the sample titeled JsonWriter *
    // MODIFIES: this
    // EFFECTS: writes JSON representation of entire application state to file
    public void writeAppState(StudentList studentList, List<University> universities) {
        JSONObject json = new JSONObject();

        json.put("students", studentListToJson(studentList));
        json.put("universities", universitiesToJson(universities));
        json.put("programs", programsToJson(universities)); 
        json.put("courses", coursesToJson(studentList)); 
        json.put("extracurriculars", extracurricularsToJson(studentList)); 

        saveToFile(json.toString(TAB));
    }


    // EFFECTS: Converts student list to JSON array
    private JSONArray studentListToJson(StudentList studentList) {
        JSONArray jsonArray = new JSONArray();
        for (Student s : studentList.getStudentList()) {
            jsonArray.put(s.toJson());
        }
        return jsonArray;
    }

    // EFFECTS: Converts all university programs into a JSON array
    public JSONArray programsToJson(List<University> universities) {
        JSONArray jsonArray = new JSONArray();
        for (University uni : universities) {
            for (Program p : uni.getPrograms()) {
                jsonArray.put(p.toJson()); 
            }
        }
        return jsonArray;
    }

    // EFFECTS: returns all courses as a JSON array from the student list
    public JSONArray coursesToJson(StudentList studentList) {
        JSONArray jsonArray = new JSONArray();
        for (Student student : studentList.getStudentList()) {
            for (Course course : student.getCourses()) {
                JSONObject courseJson = new JSONObject();
                courseJson.put("subject", course.getSubject());
                courseJson.put("grade", course.getGrade());
                jsonArray.put(courseJson);
            }
        }
        return jsonArray;
    }

    // EFFECTS: returns all extracurriculars as a JSON array from the student list
    public JSONArray extracurricularsToJson(StudentList studentList) {
        JSONArray jsonArray = new JSONArray();
        for (Student student : studentList.getStudentList()) {
            for (Extracurricular extra : student.getExtraCurricular()) {
                JSONObject extraJson = new JSONObject();
                extraJson.put("name", extra.getName());
                extraJson.put("type", extra.getType());
                jsonArray.put(extraJson);
            }
        }
        return jsonArray;
    }


    // EFFECTS: returns universities in this application as a JSON array
    public JSONArray universitiesToJson(List<University> universities) {
        JSONArray jsonArray = new JSONArray();
        for (University u : universities) {
            jsonArray.put(u.toJson());
        }
        return jsonArray;
    }

    // MODIFIES: this
    // EFFECTS: closes writer
    public void close() {
        writer.close();
    }

    // MODIFIES: this
    // EFFECTS: writes JSON to file
    private void saveToFile(String json) {
        writer.print(json);
        writer.flush(); 
    }
}

