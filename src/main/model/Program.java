package model;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;
import persistence.Writable;

// Represents a program that with the programName, its university, grade, activityType 
// and courseRequirement 
public class Program implements Writable {

    private String programName;
    private University university;
    private double grade;
    private String activityType;
    private List<Course> courseRequirement;

    // REQUIRES: programName has a non-zero length, university is not null
    // EFFECTS: Creates a program with the given name associated with the specified university.
    public Program(String programName, University university) {
        this.programName = programName;
        this.university = university;
        this.grade = 0.0;
        this.courseRequirement = new ArrayList<>();
    }

    // REQUIRES: grade > 0
    // MODIFIES: this
    // EFFECTS: Sets the admission requirements for the program.
    public void setRequirements(double grade) {
        this.grade = grade;
    }

    // REQUIRES: a valid program type
    // MODIFIES: this
    // EFFECTS: Sets the extracurricular requirements for the program.
    public void setExtracurricularRequirement(String type) {
        this.activityType = type;
    }

    // MODIFIES: this
    // EFFECTS: Adds a course to the list of required courses for the program if not already present.
    public boolean setCourseRequirements(String subject) {
        for (Course course : courseRequirement) {
            if (course.getSubject().equals(subject)) {
                return false;
            }
        }
        Course newCourse = new Course(subject);
        courseRequirement.add(newCourse);
        return true;
    }

    // EFFECTS: Returns the name of the program.
    public String getName() {
        return programName;
    }

    // EFFECTS: Returns the required grade for admission into the program.
    public double getRequiredGrade() {
        return grade;
    }

    // EFFECTS: Returns the university that offers this program.
    public University getUniversity() {
        return university;
    }

    // EFFECTS: Returns the required extracurricular activity type.
    public String getRequiredActivityType() {
        return activityType;
    }

    // EFFECTS: Returns a list of courses required for this program.
    public List<Course> getRequiredCourses() {
        return new ArrayList<>(courseRequirement);
    }

    //EFFECTS: returns 
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", programName);
        json.put("requiredGrade", grade);
        json.put("requiredActivityType", activityType);
        json.put("university", university.getName());
        json.put("requiredCourses", coursesToJson());
        return json;
    }

    // EFFECTS: returns required courses in this program as a JSON array
    private JSONArray coursesToJson() {
        JSONArray jsonArray = new JSONArray();
        for (Course c : courseRequirement) {
            JSONObject courseJson = new JSONObject();
            courseJson.put("subject", c.getSubject());
            courseJson.put("grade", c.getGrade());
            jsonArray.put(courseJson);
        }
        return jsonArray;
    }

    // EFFECTS: creates a Program object from JSON data
    public static Program fromJson(JSONObject json) {
        String name = json.getString("name");
        String universityName = json.getString("university");

        University dummyUni = new University(universityName, "");
        Program program = new Program(name, dummyUni);

        if (json.has("requiredGrade")) {
            program.setRequirements(json.getDouble("requiredGrade"));
        }
        if (json.has("requiredActivityType")) {
            program.setExtracurricularRequirement(json.getString("requiredActivityType"));
        }
        if (json.has("requiredCourses")) {
            JSONArray coursesArray = json.getJSONArray("requiredCourses");
            for (int i = 0; i < coursesArray.length(); i++) {
                JSONObject courseJson = coursesArray.getJSONObject(i);
                String subject = courseJson.getString("subject");
                program.setCourseRequirements(subject);
            }
        }
        return program;
    }
}
