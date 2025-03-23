package model;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writable;

// Represents a student with a name, grade, enrolled courses, extracurricular activities, 
// desired universities, and a selected program choice.
public class Student implements Writable {

    private String name; // name of the student
    private double grade; // grade of the student
    private List<University> listofUniversities; // universities the student wants to get into
    private List<Extracurricular> listofExtracurriculars; // extracurriculars the student has
    private List<Course> listofCourses; // courses the student is taking

    // REQUIRES: name has a non-zero length
    // EFFECTS: name of student is set to name;
    //          grade is initialized to 0.
    public Student(String name) {
        this.name = name; 
        this.grade = 0.0;
        listofCourses = new ArrayList<>();
        listofUniversities = new ArrayList<>();
        listofExtracurriculars = new ArrayList<>();
    }

    // MODIFIES: this 
    // EFFECTS: Adds an extracurricular to the list of extracurriculars
    public boolean addExtraCurricular(String name, String type) {
        Extracurricular newExtracurricular = new Extracurricular(name, type); 
        if (newExtracurricular.isValidActivity()) {
            listofExtracurriculars.add(newExtracurricular); 
            return true; 
        }
        return false; 
    }

    // MODIFIES: this
    // EFFECTS: Adds a university with a unique name to the list of universities
    public boolean addUniversity(University newUniversity) {
        if (!listofUniversities.contains(newUniversity)) {
            listofUniversities.add(newUniversity);
            return true;
        }
        return false;
    }

    // MODIFIES: this
    // EFFECTS: Deletes a university from the list
    public boolean deleteUniversity(University deleteUniversity) {
        if (listofUniversities.contains(deleteUniversity)) { 
            listofUniversities.remove(deleteUniversity);
            return true;
        }
        return false;
    }

    // MODIFIES: this
    // EFFECTS: Adds a course to the student's list if it is not already there
    public boolean addCourse(String subject, double grade) {
        for (Course course : listofCourses) {
            if (course.getSubject().equals(subject)) {
                return false; 
            }
        }
    
        Course newCourse = new Course(subject);
        newCourse.setGrade(grade);
        listofCourses.add(newCourse);
        return true;
    }

    // MODIFIES: this 
    // EFFECTS: Drops a course from the list of courses the student is taking
    public boolean dropCourse(String droppedSubject) {
        for (Course course : listofCourses) {
            if (course.getSubject().equals(droppedSubject)) {
                listofCourses.remove(course); 
                return true; 
            }
        }
        return false; 
    }

    // REQUIRES: newGrade > 0.0
    // MODIFIES: this 
    // EFFECTS: Changes the grade of the student
    public void changeGrade(double newGrade) {
        this.grade = newGrade; 
    }
    
    // REQUIRES: All course grades >= 0.0
    // MODIFIES: this
    // EFFECTS: Calculates and updates the average grade of all the student's courses
    public double calculateGrade() {
        double total = 0.0; 
        int count = 0; 
        for (Course course : listofCourses) {
            total += course.getGrade();
            count++;
        }
        if (count == 0) {
            return 0.0; 
        }
        double averageGrade = total / count; 
        this.grade = averageGrade; 
        return averageGrade;
    }

    // REQUIRES: a valid program from the university
    // EFFECTS: Returns a list of courses required for the given program that the student is missing
    public List<Course> coursesRequired(Program program) {
        List<Course> requiredCourses = program.getRequiredCourses();
        List<Course> missingCourses = new ArrayList<>();
    
        for (Course requiredCourse : requiredCourses) {
            boolean hasCourse = false;
            for (Course studentCourse : listofCourses) {
                if (studentCourse.getSubject().equals(requiredCourse.getSubject())) {
                    hasCourse = true;
                    break;
                }
            }
            if (!hasCourse) {
                missingCourses.add(requiredCourse);
            }
        }
        return missingCourses;
    }

    // EFFECTS: Returns the student's name
    public String getName() {
        return name; 
    }

    // EFFECTS: Returns the student's grade
    public double getGrade() {
        return grade;
    }

    // EFFECTS: Returns the list of universities the student is interested in
    public List<University> getUniversities() {
        return listofUniversities; 
    }

    // EFFECTS: Returns the list of extracurriculars the student is involved in
    public List<Extracurricular> getExtraCurricular() {
        return listofExtracurriculars; 
    }

    // EFFECTS: Returns the list of courses the student is taking
    public List<Course> getCourses() {
        return listofCourses;  
    }



    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", name);
        json.put("grade", grade);
        json.put("universities", universitiesToJson());
        json.put("courses", coursesToJson());
        json.put("extracurriculars", extracurricularsToJson());
        return json;
    }

    // EFFECTS: returns universities as a JSON array
    private JSONArray universitiesToJson() {
        JSONArray jsonArray = new JSONArray();
        for (University u : listofUniversities) {
            JSONObject universityJson = new JSONObject();
            universityJson.put("name", u.getName());
            universityJson.put("location", u.getLocation());
            jsonArray.put(universityJson);
        }
        return jsonArray;
    }

// EFFECTS: returns courses as a JSON array
    private JSONArray coursesToJson() {
        JSONArray jsonArray = new JSONArray();
        for (Course c : listofCourses) {
            JSONObject courseJson = new JSONObject();
            courseJson.put("subject", c.getSubject());
            courseJson.put("grade", c.getGrade());
            jsonArray.put(courseJson);
        }
        return jsonArray;
    }

// EFFECTS: returns extracurriculars as a JSON array
    private JSONArray extracurricularsToJson() {
        JSONArray jsonArray = new JSONArray();
        for (Extracurricular e : listofExtracurriculars) {
            JSONObject extracurricularJson = new JSONObject();
            extracurricularJson.put("name", e.getName());
            extracurricularJson.put("type", e.getType());
            extracurricularJson.put("hours", e.getHours());
            jsonArray.put(extracurricularJson);
        }
        return jsonArray;
    }

    // EFFECTS: Creates a Student object from a JSON object
    public static Student fromJson(JSONObject json) {
        Student student = new Student(json.getString("name"));

        JSONArray coursesArray = json.getJSONArray("courses");
        for (int i = 0; i < coursesArray.length(); i++) {
            JSONObject courseJson = coursesArray.getJSONObject(i);
            student.addCourse(courseJson.getString("subject"), courseJson.getDouble("grade"));
        }

        JSONArray extracurricularsArray = json.getJSONArray("extracurriculars");
        for (int i = 0; i < extracurricularsArray.length(); i++) {
            JSONObject extraJson = extracurricularsArray.getJSONObject(i);
            student.addExtraCurricular(extraJson.getString("name"), extraJson.getString("type"));
        }

        return student;
    }

}
