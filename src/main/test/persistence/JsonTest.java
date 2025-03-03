package test.persistence;

import model.Student;
import model.University;
import model.Program;
import model.Course;
import model.Extracurricular;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class JsonTest {
    
    // EFFECTS: Checks if the given Student matches expected values by comparing name and grade
    void checkStudent(String expectedName, double expectedGrade, Student actual) {
        assertEquals(expectedName, actual.getName());
        assertEquals(expectedGrade, actual.getGrade(), 0.01);
    }

    // EFFECTS: Checks if the given University matches expected name and location
    void checkUniversity(String expectedName, String expectedLocation, University university) {
        assertEquals(expectedName, university.getName());
        assertEquals(expectedLocation, university.getLocation());
    }

    // EFFECTS: Checks if the given Course matches expected subject and grade
    void checkCourse(String expectedSubject, double expectedGrade, Course course) {
        assertEquals(expectedSubject, course.getSubject());
        assertEquals(expectedGrade, course.getGrade());
    }

    // EFFECTS: Checks if the given Extracurricular matches expected name and type
    void checkExtracurricular(String expectedName, String expectedType, Extracurricular extracurricular) {
        assertEquals(expectedName, extracurricular.getName());
        assertEquals(expectedType, extracurricular.getType());
    }

    // EFFECTS: Checks if the given Program matches expected name, required grade, and required activity type
    void checkProgram(String expectedName, double expectedGrade, String expectedActivity, Program actual) {
        assertEquals(expectedName, actual.getName());
        assertEquals(expectedGrade, actual.getRequiredGrade(), 0.01);
        assertEquals(expectedActivity, actual.getRequiredActivityType());
    }
}
