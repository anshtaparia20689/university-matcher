package model;

import java.util.ArrayList;
import java.util.List;

public class Extracurricular {

    private String name; // Name of Activity
    private String type; // The type of activity is it
    private int hours; // number of hours partipacted in the activity

    /*
     * REQUIRES: Name and type has to be a non-zero length
     * EFFECTS: Creates an extracurricular activity with the given name and type.
     */

    public Extracurricular(String name, String type) {
        this.name = name; 
        this.type = type; 
        this.hours = 0; 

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
        List<String> validActivites = new ArrayList<String>();
        validActivites.add("Academic");
        validActivites.add("Sports"); 
        validActivites.add("Arts");  
        validActivites.add("Volunteering");
        validActivites.add("Leadership");

        for (String activites : validActivites) {
            if (activites.equals(type)) {
                return true;
            }
        }
        return false; 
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

    

}
