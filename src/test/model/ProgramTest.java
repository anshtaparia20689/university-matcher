package model;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ProgramTest {

    private Program program;
    private University university;

    @BeforeEach
    void runBefore() {
        university = new University("UBC", "Vancouver");
        program = new Program("Computer Science", university);
    }

    @Test
    void testConstructor() {
        assertEquals("Computer Science", program.getName());
        assertEquals(university, program.getUniversity());
        assertEquals(0.0, program.getRequiredGrade(), 0);
        assertEquals(0, program.getRequiredCourses().size());
    }

    @Test
    void testSetRequirements() {
        program.setRequirements(85.0);
        assertEquals(85.0, program.getRequiredGrade(), 0);

        program.setRequirements(90.5);
        assertEquals(90.5, program.getRequiredGrade(), 0);
    }

    @Test
    void testSetExtracurricularRequirement() {
        program.setExtracurricularRequirement("Sports");
        assertEquals("Sports", program.getRequiredActivityType());

        program.setExtracurricularRequirement("Arts");
        assertEquals("Arts", program.getRequiredActivityType());
    }

    @Test
    void testSetCourseRequirements() {
        assertTrue(program.setCourseRequirements("Math"));
        assertEquals(1, program.getRequiredCourses().size());
        assertEquals("Math", program.getRequiredCourses().get(0).getSubject());

        assertFalse(program.setCourseRequirements("Math"));
        assertEquals(1, program.getRequiredCourses().size());

        assertTrue(program.setCourseRequirements("Physics"));
        assertEquals(2, program.getRequiredCourses().size());
        assertEquals("Physics", program.getRequiredCourses().get(1).getSubject());
    }

    @Test
    void testGetRequiredCourses() {
        List<Course> requiredCourses = program.getRequiredCourses();
        assertEquals(0, requiredCourses.size());

        program.setCourseRequirements("Math");
        program.setCourseRequirements("Physics");

        requiredCourses = program.getRequiredCourses();
        assertEquals(2, requiredCourses.size());
        assertEquals("Math", requiredCourses.get(0).getSubject());
        assertEquals("Physics", requiredCourses.get(1).getSubject());
    }

    @Test
    void testToJson() {
        University university = new University("UBC", "Vancouver");
        Program program = new Program("CS", university);
        program.setRequirements(90.0);
        program.setExtracurricularRequirement("Leadership");

        JSONObject json = program.toJson();
        assertEquals("CS", json.getString("name"));
        assertEquals(90.0, json.getDouble("requiredGrade"));
        assertEquals("Leadership", json.getString("requiredActivityType"));
    }

    @Test
    void testCoursesToJson() {
        Course course1 = new Course("Math");
        course1.setGrade(90.0);
        Course course2 = new Course("Physics");
        course2.setGrade(85.5);

        program.setCourseRequirements(course1.getSubject());
        program.setCourseRequirements(course2.getSubject());

        JSONObject json = program.toJson();
        JSONArray coursesArray = json.getJSONArray("requiredCourses");

        assertEquals(2, coursesArray.length());

        JSONObject courseJson1 = coursesArray.getJSONObject(0);
        assertEquals("Math", courseJson1.getString("subject"));

        JSONObject courseJson2 = coursesArray.getJSONObject(1);
        assertEquals("Physics", courseJson2.getString("subject"));
    }
    
    @Test
    void testFromJsonWithAllFields() {
        JSONObject json = new JSONObject();
        json.put("name", "CS");
        json.put("university", "UBC");
        json.put("requiredGrade", 88.5);
        json.put("requiredActivityType", "Volunteering");

        JSONArray courses = new JSONArray();
        JSONObject course1 = new JSONObject();
        course1.put("subject", "Math");
        JSONObject course2 = new JSONObject();
        course2.put("subject", "Physics");
        courses.put(course1);
        courses.put(course2);

        json.put("requiredCourses", courses);

        Program p = Program.fromJson(json);
        assertEquals("CS", p.getName());
        assertEquals("UBC", p.getUniversity().getName());
        assertEquals(88.5, p.getRequiredGrade());
        assertEquals("Volunteering", p.getRequiredActivityType());
        assertEquals(2, p.getRequiredCourses().size());
        assertEquals("Math", p.getRequiredCourses().get(0).getSubject());
        assertEquals("Physics", p.getRequiredCourses().get(1).getSubject());
    }

    @Test
    void testFromJsonWithMinimalFields() {
        JSONObject json = new JSONObject();
        json.put("name", "Biology");
        json.put("university", "UBC");

        Program p = Program.fromJson(json);
        assertEquals("Biology", p.getName());
        assertEquals("UBC", p.getUniversity().getName());
        assertEquals(0.0, p.getRequiredGrade());
        assertNull(p.getRequiredActivityType());
        assertTrue(p.getRequiredCourses().isEmpty());
    }
}