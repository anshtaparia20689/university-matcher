package model;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writable;

// Represents a university with a name, location, admission rate, and offered programs.
public class University implements Writable {

    private String name; // Name of the university
    private String location; // Location of the university
    private double admissionRate; // How selective the university is
    private List<Program> listOfPrograms; // List of programs that the university offers

    // REQUIRES: name and location have non-zero length
    // EFFECTS: Creates a university with the given name and location.
    public University(String name, String location) {
        this.name = name; 
        this.location = location;
        this.admissionRate = 0.0; 
        listOfPrograms = new ArrayList<>();
    }

    // REQUIRES: programName has a non-zero length
    // MODIFIES: this
    // EFFECTS: Adds a new program with the given name to the university. 
    //          The program must be unique (not already in the list).
    public boolean addProgram(String programName) {
        for (Program program : listOfPrograms) {
            if (program.getName().equals(programName)) {
                return false; 
            }
        }
        Program newProgram = new Program(programName, this);
        listOfPrograms.add(newProgram);
        return true;
    }

    // MODIFIES: this
    // EFFECTS: Removes a program from the university if it exists.
    public boolean removeProgram(String programName) {
        if (listOfPrograms.size() == 0) {
            return false; 
        }
        for (Program program : listOfPrograms) {
            if (program.getName().equals(programName)) {
                listOfPrograms.remove(program);
                return true;
            }
        }
        return false;
    }

    // EFFECTS : Returns a specific program in the unversity; 
    //           otherwise null 
    public Program getProgramByName(String programName) {
        for (Program program : listOfPrograms) { 
            if (program.getName().equalsIgnoreCase(programName)) {
                return program;
            }
        }
        return null; 
    }

    // REQUIRES: newAdmissionRate > 0 
    // MODIFIES: this 
    // EFFECTS: Changes the admission rate of the university.
    public void changeAdmissionRate(double newAdmissionRate) {
        this.admissionRate = newAdmissionRate; 
    }

    // EFFECTS: Checks if a program with the given name exists in the university.
    public boolean isThereProgram(String programName) {
        for (Program program : listOfPrograms) {
            if (program.getName().equals(programName)) {
                return true; 
            }
        }
        return false;  
    }

    // EFFECTS: Returns the name of the university.
    public String getName() {
        return name; 
    }

    // EFFECTS: Returns the location of the university.
    public String getLocation() {
        return location;  
    }

    // EFFECTS: Returns the list of programs offered by the university.
    public List<Program> getPrograms() {
        return new ArrayList<>(listOfPrograms);
    }

    // EFFECTS: Returns the admission rate of the university.
    public double getAdmissionRate() {
        return admissionRate;
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", name);
        json.put("location", location);
        json.put("admissionRate", admissionRate);
        json.put("programs", programsToJson());
        return json;
    }
    
    // EFFECTS: returns programs in this university as a JSON array
    private JSONArray programsToJson() {
        JSONArray jsonArray = new JSONArray();
        for (Program p : listOfPrograms) {
            jsonArray.put(p.toJson());
        }
        return jsonArray;
    }

    // EFFECTS: Creates a University from a JSONObject
    public static University fromJson(JSONObject json) {
        University uni = new University(json.getString("name"), json.getString("location"));
        uni.changeAdmissionRate(json.getDouble("admissionRate"));
    
        if (json.has("programs")) {
            JSONArray programsArray = json.getJSONArray("programs");
            for (int i = 0; i < programsArray.length(); i++) {
                JSONObject programJson = programsArray.getJSONObject(i);
                Program program = Program.fromJson(programJson);
                String programName = program.getName();
                uni.addProgram(programName); 
            }
        }
    
        return uni;
    }
    
}
