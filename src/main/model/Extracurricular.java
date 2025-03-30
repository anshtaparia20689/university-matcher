package model;

import java.util.Arrays;
import java.util.List;

import org.json.JSONObject;

import persistence.Writable;

// Represents an extracurricular activity with a name, type, and associated participation hours.
public class Extracurricular implements Writable {
    

    private String name; // Name of Activity
    private String type; // The type of activity is it
    private int hours; // number of hours partipacted in the activity
    private List<String> validActivites; // VALID ACTIVITES 

    /*
     * REQUIRES: Name and type has to be a non-zero length
     * EFFECTS: Creates an extracurricular activity with the given name and type.
     */

    public Extracurricular(String name, String type) {
        this.name = name; 
        this.type = type; 
        this.hours = 0;
        validActivites = Arrays.asList(
        "Academic", "Sports", "Arts", "Volunteering", "Leadership" 
    ); 

    }

    // REQUIRES: hours > 0
    // MODIFIES: this
    // EFFECTS: Adds the specified number of hours to the extracurricular activity.
    public void addHours(int hours) {
        this.hours += hours; 
    }

     // EFFECTS: Returns true if the program is valid, meaning it fits at least one of the 
    //          five categories: Academic, Sports, Arts, Volunteering, or Leadership.
    public boolean isValidActivity() {
        return validActivites.contains(type);
    }

    public String getName() {
        return name; 
    }

    public String getType() {
        return type; 
    }

    public int getHours() {
        return hours; 
    }

    // EFFECTS: Returns a JSON object containing this extracurricular's name, type, and hours.
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", name);
        json.put("type", type);
        json.put("hours", hours);
        return json;
    }      
}
