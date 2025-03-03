package model;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class UniversityTest {

    private University university;
    private University university2;

    @BeforeEach
    void runBefore() {
        university = new University("UBC", "Vancouver");
        university2 = new University("UOFT", "Toronto");
    }

    @Test
    void testConstructor() {
        assertEquals("UBC", university.getName());
        assertEquals("Vancouver", university.getLocation());
        assertEquals(0.0, university.getAdmissionRate(), 0);
        assertEquals(0, university.getPrograms().size());
    }

    @Test
    void testAddProgram() {
        assertTrue(university.addProgram("Computer Science"));
        assertEquals(1, university.getPrograms().size());
        assertEquals("Computer Science", university.getPrograms().get(0).getName());

        assertFalse(university.addProgram("Computer Science"));
        assertEquals(1, university.getPrograms().size());

        assertTrue(university.addProgram("Arts"));
        assertEquals(2, university.getPrograms().size());
    }

    @Test
    void testRemoveProgram() {
        university.addProgram("Computer Science");
        university.addProgram("Arts");

        assertTrue(university.removeProgram("Computer Science"));
        assertEquals(1, university.getPrograms().size());
        assertEquals("Arts", university.getPrograms().get(0).getName());
        assertFalse(university2.removeProgram("Arts"));
        assertFalse(university.removeProgram("Medicine"));
        assertEquals(1, university.getPrograms().size());

        assertTrue(university.removeProgram("Arts"));
        assertEquals(0, university.getPrograms().size());

    }

    @Test
    public void testGetProgramByName() {
        university.addProgram("Computer Science");
        university.addProgram("Mathematics");
    
        assertNotNull(university.getProgramByName("Computer Science"));
        assertEquals("Computer Science", university.getProgramByName("Computer Science").getName());
    
        assertNotNull(university.getProgramByName("Mathematics"));
        assertEquals("Mathematics", university.getProgramByName("Mathematics").getName());
    
        assertNull(university.getProgramByName("Physics")); // Should still return null
    }
    


    

    @Test
    void testChangeAdmissionRate() {
        university.changeAdmissionRate(50.0);
        assertEquals(50.0, university.getAdmissionRate(), 0);

        university.changeAdmissionRate(75.5);
        assertEquals(75.5, university.getAdmissionRate(), 0);
    }

    @Test
    void testIsThereProgram() {
        university.addProgram("Computer Science");
        university.addProgram("Arts");

        assertTrue(university.isThereProgram("Computer Science"));

        assertFalse(university.isThereProgram("Medicine"));

        assertTrue(university.isThereProgram("Arts"));
    }

    @Test
    void testGetPrograms() {
        List<Program> programs = university.getPrograms();
        assertEquals(0, programs.size());

        university.addProgram("Computer Science");
        university.addProgram("Arts");

        programs = university.getPrograms();
        assertEquals(2, programs.size());
        assertEquals("Computer Science", programs.get(0).getName());
        assertEquals("Arts", programs.get(1).getName());
    }
    @Test
    void testToJson() {
    University university = new University("MIT", "Boston");
    university.addProgram("AI");

    JSONObject json = university.toJson();
    assertEquals("MIT", json.getString("name"));
    assertEquals("Boston", json.getString("location"));

    JSONArray programsArray = json.getJSONArray("programs");
    assertEquals(1, programsArray.length());
    }

    @Test
    void testUniversitiesToJson() {
    University university1 = new University("Harvard", "USA");
    University university2 = new University("MIT", "USA");
    Student student = new Student("John");

    student.addUniversity(university1);
    student.addUniversity(university2);

    JSONObject json = student.toJson();
    JSONArray universitiesArray = json.getJSONArray("universities");

    assertEquals(2, universitiesArray.length());

    JSONObject universityJson1 = universitiesArray.getJSONObject(0);
    assertEquals("Harvard", universityJson1.getString("name"));
    assertEquals("USA", universityJson1.getString("location"));

    JSONObject universityJson2 = universitiesArray.getJSONObject(1);
    assertEquals("MIT", universityJson2.getString("name"));
    assertEquals("USA", universityJson2.getString("location"));
}


}