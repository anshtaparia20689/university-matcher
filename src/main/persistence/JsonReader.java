package persistence;

import model.University;
import model.Program;
import model.StudentList;
import model.Student;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import org.json.*;

// Represents a reader that reads student and university data from a JSON file 
// and reconstructs corresponding objects.
public class JsonReader {
    private String source;

    // * Code is taken from the sample titeled JsonReader *
    // EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {
        this.source = source;
    }

    // * Code is taken from the sample titeled JsonReader *
    // EFFECTS: reads the entire application state from file and returns it
    public JSONObject readAppState() throws IOException {
        String jsonData = readFile(source);
        return new JSONObject(jsonData);
    }

    // EFFECTS: reads student list from file and returns it
    public StudentList readStudentList(JSONObject jsonObject) {
        StudentList studentList = new StudentList();
        addStudents(studentList, jsonObject);
        return studentList;
    }

    // EFFECTS: reads universities from file and returns a list of University objects
    public List<University> readUniversities(JSONObject jsonObject) {
        List<University> universities = new ArrayList<>();
    
        JSONArray universitiesArray = jsonObject.getJSONArray("universities");
    
        for (Object obj : universitiesArray) {
            JSONObject universityJson = (JSONObject) obj;
            University university = parseUniversity(universityJson);
            universities.add(university);
        }
        return universities;
    }
    
    // * Code is taken from the sample titeled JsonReader *
    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(contentBuilder::append);
        }

        return contentBuilder.toString();
    }

    // EFFECTS: parses university from JSON object and returns it
    private University parseUniversity(JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        String location = jsonObject.getString("location");
        double admissionRate = jsonObject.optDouble("admissionRate", 0.0);
        
        University university = new University(name, location);
        university.changeAdmissionRate(admissionRate);
        
        addPrograms(university, jsonObject);
        return university;
    }

    // EFFECTS: parses programs from JSON object and adds them to university
    private void addPrograms(University university, JSONObject jsonObject) {    
        
        JSONArray programsArray = jsonObject.getJSONArray("programs");
        for (Object obj : programsArray) {
            JSONObject programJson = (JSONObject) obj;
            addProgram(university, programJson);
        }
    }

    // EFFECTS: parses program from JSON object and adds it to university
    private void addProgram(University university, JSONObject jsonObject) {
        String name = jsonObject.optString("name", "Unknown Program");
        double requiredGrade = jsonObject.optDouble("requiredGrade", 0.0);
        String activityType = jsonObject.optString("activityType", "None");

        Program program = new Program(name, university);
        program.setRequirements(requiredGrade);
        program.setExtracurricularRequirement(activityType);

        addCoursesToProgram(program, jsonObject);
        university.addProgram(name);
    }

    // EFFECTS: parses and adds required courses to a program
    private void addCoursesToProgram(Program program, JSONObject jsonObject) {
        
        JSONArray courses = jsonObject.getJSONArray("requiredCourses");
        for (Object c : courses) {
            JSONObject courseJson = (JSONObject) c;
            String subject = courseJson.getString("subject");
            double grade = courseJson.getDouble("grade");

            program.setCourseRequirements(subject);
        }
    }

    // EFFECTS: parses students from JSON object and adds them to student list
    private void addStudents(StudentList studentList, JSONObject jsonObject) {
        
        JSONArray studentsArray = jsonObject.getJSONArray("students");
        for (Object obj : studentsArray) {
            JSONObject studentJson = (JSONObject) obj;
            addStudent(studentList, studentJson);
        }
    }

// EFFECTS: Parses a student from JSON and adds it to the student list
    private void addStudent(StudentList studentList, JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        double grade = jsonObject.optDouble("grade", 0.0);
        
        studentList.addStudent(name);

        Student student = studentList.findStudentByName(name);

        student.changeGrade(grade);
        addUniversitiesToStudent(student, jsonObject);
        addCoursesToStudent(student, jsonObject);
        addExtracurricularsToStudent(student, jsonObject);
    }


    // EFFECTS: parses and adds universities to a student
    private void addUniversitiesToStudent(Student student, JSONObject jsonObject) {
        
        JSONArray universitiesArray = jsonObject.getJSONArray("universities");
        for (Object obj : universitiesArray) {
            JSONObject universityJson = (JSONObject) obj;
            String name = universityJson.getString("name");
            String location = universityJson.getString("location");

            University university = new University(name, location);
            student.addUniversity(university);
        }
    }

    // EFFECTS: parses and adds courses to a student
    private void addCoursesToStudent(Student student, JSONObject jsonObject) {
        
        JSONArray coursesArray = jsonObject.getJSONArray("courses");
        for (Object obj : coursesArray) {
            JSONObject courseJson = (JSONObject) obj;
            String subject = courseJson.getString("subject");
            double grade = courseJson.optDouble("grade", 0.0);

            student.addCourse(subject, grade);
        }
    }

    // EFFECTS: parses and adds extracurriculars to a student
    private void addExtracurricularsToStudent(Student student, JSONObject jsonObject) {
        
        JSONArray extracurricularsArray = jsonObject.getJSONArray("extracurriculars");
        for (Object obj : extracurricularsArray) {
            JSONObject extraJson = (JSONObject) obj;
            String name = extraJson.getString("name");
            String type = extraJson.getString("type");

            student.addExtraCurricular(name, type);
        }
    }


}

