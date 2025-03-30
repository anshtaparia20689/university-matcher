package persistence;

import org.json.JSONObject;

// Interface that represents an object that can be converted into a JSON object 
// for data storage and retrieval.
public interface Writable {
    JSONObject toJson();
}
