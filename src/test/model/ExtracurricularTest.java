package model;

import static org.junit.jupiter.api.Assertions.*;

import org.json.JSONObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ExtracurricularTest {

    private Extracurricular extracurricular;

    @BeforeEach
    void runBefore() {
        extracurricular = new Extracurricular("Basketball", "Sports");
    }

    @Test
    void testConstructor() {
        assertEquals("Basketball", extracurricular.getName());
        assertEquals("Sports", extracurricular.getType());
        assertEquals(0, extracurricular.getHours());
    }
    

    @Test
    void testAddHours() {
        extracurricular.addHours(10);
        assertEquals(10, extracurricular.getHours());

        extracurricular.addHours(5);
        assertEquals(15, extracurricular.getHours());
    }

    @Test
    void testIsValidActivity() {
        assertTrue(extracurricular.isValidActivity());

        Extracurricular invalidActivity = new Extracurricular("Gaming", "Entertainment");
        assertFalse(invalidActivity.isValidActivity());

        Extracurricular academicActivity = new Extracurricular("Math Club", "Academic");
        assertTrue(academicActivity.isValidActivity());

        Extracurricular artsActivity = new Extracurricular("Choir", "Arts");
        assertTrue(artsActivity.isValidActivity());

        Extracurricular volunteeringActivity = new Extracurricular("Food Drive", "Volunteering");
        assertTrue(volunteeringActivity.isValidActivity());

        Extracurricular leadershipActivity = new Extracurricular("Student Council", "Leadership");
        assertTrue(leadershipActivity.isValidActivity());
    }

    @Test
    void testToJson() {
        Extracurricular activity = new Extracurricular("Chess", "Academic");
        activity.addHours(5);
        JSONObject json = activity.toJson();

        assertEquals("Chess", json.getString("name"));
        assertEquals("Academic", json.getString("type"));
        assertEquals(5, json.getInt("hours"));
    }

}