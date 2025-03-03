package test.persistence;

import model.Student;
import model.StudentList;
import model.University;
import persistence.JsonReader;
import persistence.JsonWriter;
import model.Program;

import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class JsonWriterTest extends JsonTest {

    @Test
    void testWriterInvalidFile() {
        try {
            StudentList studentList = new StudentList();
            JsonWriter writer = new JsonWriter("./data/my\0illegal:fileName.json");
            writer.open();
            fail("IOException was expected");
        } catch (IOException e) {
            // Test passes
        }
    }

    @Test
    void testWriterEmptyStudentList() {
        try {
            StudentList studentList = new StudentList();
            JsonWriter writer = new JsonWriter("./data/testWriterEmptyCollegeApp.json");
            writer.open();
            writer.writeAppState(studentList, List.of());
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterEmptyCollegeApp.json");
            studentList = reader.readStudentList(reader.readAppState());

            assertEquals(0, studentList.getStudentList().size());

        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    void testWriterGeneralStudentList() {
        try {
            StudentList studentList = new StudentList();
            Student student = new Student("John Doe");
            student.changeGrade(0.0);  // Default grade in JSON is 0

            studentList.addStudent(student.getName());

            JsonWriter writer = new JsonWriter("./data/testWriterGeneralCollegeAppProgram.json");
            writer.open();
            writer.writeAppState(studentList, List.of());
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterGeneralCollegeAppProgram.json");
            studentList = reader.readStudentList(reader.readAppState());
            List<Student> students = studentList.getStudentList();

            assertEquals(1, students.size());
            checkStudent("John Doe", 0.0, students.get(0));

        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    void testProgramsToJson() {
        University university = new University("UBC", "Vancouver");
        Program program1 = new Program("Computer Science", university);
        program1.setRequirements(85.0);
        program1.setExtracurricularRequirement("Academic");

        Program program2 = new Program("Arts", university);
        program2.setRequirements(75.0);
        program2.setExtracurricularRequirement("Arts");

        university.addProgram(program1.getName());
        university.addProgram(program2.getName());

        List<University> universities = new ArrayList<>();
        universities.add(university);

        JsonWriter writer = new JsonWriter("./data/test.json");
        JSONArray programsJson = writer.programsToJson(universities);

        assertEquals(2, programsJson.length());

    }

    
    @Test
    void testCoursesToJson() {
        Student student = new Student("John Doe");
        student.addCourse("Math", 90.0);
        student.addCourse("Physics", 85.0);

        StudentList studentList = new StudentList();
        studentList.addStudent(student.getName());
        Student foundStudent = studentList.findStudentByName("John Doe");
        assertNotNull(foundStudent, "Student should exist in the list");
        
        foundStudent.addCourse("Math", 90.0);
        foundStudent.addCourse("Physics", 85.0);

        JsonWriter writer = new JsonWriter("./data/test.json");
        JSONArray coursesJson = writer.coursesToJson(studentList);

        assertEquals(2, coursesJson.length());

        JSONObject course1Json = coursesJson.getJSONObject(0);
        assertEquals("Math", course1Json.getString("subject"));
        assertEquals(90.0, course1Json.getDouble("grade"));

        JSONObject course2Json = coursesJson.getJSONObject(1);
        assertEquals("Physics", course2Json.getString("subject"));
        assertEquals(85.0, course2Json.getDouble("grade"));
    }


    @Test
    void testExtracurricularsToJson() {
        Student student = new Student("John Doe");
        student.addExtraCurricular("Basketball", "Sports");
        student.addExtraCurricular("Choir", "Arts");

        StudentList studentList = new StudentList();
        studentList.addStudent(student.getName());

        Student foundStudent = studentList.findStudentByName("John Doe");
        assertNotNull(foundStudent, "Student should exist in the list");
        
        foundStudent.addExtraCurricular("Basketball", "Sports");
        foundStudent.addExtraCurricular("Choir", "Arts");

        JsonWriter writer = new JsonWriter("./data/test.json");
        JSONArray extracurricularsJson = writer.extracurricularsToJson(studentList);

        assertEquals(2, extracurricularsJson.length());

        JSONObject extra1Json = extracurricularsJson.getJSONObject(0);
        assertEquals("Basketball", extra1Json.getString("name"));
        assertEquals("Sports", extra1Json.getString("type"));

        JSONObject extra2Json = extracurricularsJson.getJSONObject(1);
        assertEquals("Choir", extra2Json.getString("name"));
        assertEquals("Arts", extra2Json.getString("type"));
    }

    @Test
    void testUniversitiesToJson() {
        List<University> universities = new ArrayList<>();
        University ubc = new University("UBC", "Vancouver");
        ubc.changeAdmissionRate(50.0);
        University harvard = new University("Harvard", "Cambridge");
        harvard.changeAdmissionRate(5.0);
        
        universities.add(ubc);
        universities.add(harvard);

        JsonWriter writer = new JsonWriter("./data/test.json");
        JSONArray jsonArray = writer.universitiesToJson(universities);

        assertEquals(2, jsonArray.length());

        JSONObject ubcJson = jsonArray.getJSONObject(0);
        assertEquals("UBC", ubcJson.getString("name"));
        assertEquals("Vancouver", ubcJson.getString("location"));
        assertEquals(50.0, ubcJson.getDouble("admissionRate"));

        JSONObject harvardJson = jsonArray.getJSONObject(1);
        assertEquals("Harvard", harvardJson.getString("name"));
        assertEquals("Cambridge", harvardJson.getString("location"));
        assertEquals(5.0, harvardJson.getDouble("admissionRate"));
    }
    


}

