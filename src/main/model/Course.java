package model;

import org.json.JSONObject;

import persistence.Writable;

// Represents a course with a subject name and a grade earned by a student.
public class Course implements Writable {

    private String subject; // Subject of the Course
    private double grade;  // given grade to that course 

    /*
     * REQUIRES: subject has a non-zero length
     * EFFECTS: Creates a course with the given subject.
     */
    public Course(String subject) {
        this.subject = subject;
        this.grade = 0.0;

    }

    // REQUIRES: grade >= 0 
    // MODIFIES: this 
    // EFFECTS: Sets the grade for the course.
    public void setGrade(double grade) {
        this.grade = grade; 
    }


    public String getSubject() {
        return subject;
    }

    public double getGrade() {
        return grade; 
    }

    // EFFECTS: Returns a JSON object containing this course's subject and grade.
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("subject", subject);
        json.put("grade", grade);
        return json;
    }






    

}
