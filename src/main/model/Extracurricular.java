package model;

public class Extracurricular {

    /*
     * REQUIRES: Name and type has to be a non-zero length
     * EFFECTS: Creates an extracurricular activity with the given name and type.
     */

    public Extracurricular(String name, String type) {

    }

    // REQUIRES: hours > 0
    // MODIFIES: this
    // EFFECTS: Adds the specified number of hours to the extracurricular activity.
    public void addHours(int hours) {
        // stub
    }

     // EFFECTS: Returns true if the program is valid, meaning it fits at least one of the 
    //          five categories: Academic, Sports, Arts, Volunteering, or Leadership.
    public boolean isValidActivity() {
        return false;
    }


    public String getName() {
        return null; 
    }

    public String getType() {
        return null; 
    }

    public int getHours() {
        return 0; 
    }

    

}
