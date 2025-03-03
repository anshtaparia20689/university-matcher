package persistence;

import org.json.JSONObject;

// Interface that represents an object that can be converted into a JSON object 
// for data storage and retrieval.
public interface Writable {
    // EFFECTS: returns this as JSON object
    JSONObject toJson();
}
