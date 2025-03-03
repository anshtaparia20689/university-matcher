package test.persistence;

import model.Student;
import model.University;
import model.Program;
import model.Course;
import model.Extracurricular;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class JsonTest {
    // EFFECTS: Checks if the given Student matches expected values
    void checkStudent(String expectedName, double expectedGrade, Student actual) {
        assertEquals(expectedName, actual.getName());
        assertEquals(expectedGrade, actual.getGrade(), 0.01);
    }

    void checkUniversity(String expectedName, String expectedLocation, University university) {
        assertEquals(expectedName, university.getName());
        assertEquals(expectedLocation, university.getLocation());
    }

    void checkCourse(String expectedSubject, double expectedGrade, Course course) {
        assertEquals(expectedSubject, course.getSubject());
        assertEquals(expectedGrade, course.getGrade());
    }

    void checkExtracurricular(String expectedName, String expectedType, Extracurricular extracurricular) {
        assertEquals(expectedName, extracurricular.getName());
        assertEquals(expectedType, extracurricular.getType());
    }

    // EFFECTS: Checks if the given Program matches expected values
    void checkProgram(String expectedName, double expectedGrade, String expectedActivity, Program actual) {
        assertEquals(expectedName, actual.getName());
        assertEquals(expectedGrade, actual.getRequiredGrade(), 0.01);
        assertEquals(expectedActivity, actual.getRequiredActivityType());
    }
}