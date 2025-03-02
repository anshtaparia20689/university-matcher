package model;

import model.Course;
import org.json.JSONObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CourseTest {
    private Course course;

    @BeforeEach
    void runBefore() {
        course = new Course("Math");
    }

    @Test
    void testConstructor() {
        assertEquals("Math", course.getSubject());
        assertEquals(0.0, course.getGrade(), 0.01);
    }

    @Test
    void testSetGrade() {
        course.setGrade(85.5);
        assertEquals(85.5, course.getGrade(), 0.01);
    }

    @Test
    void testToJson() {
        course.setGrade(95.0);
        JSONObject json = course.toJson();

        assertEquals("Math", json.getString("subject"));
        assertEquals(95.0, json.getDouble("grade"));
    }
}
