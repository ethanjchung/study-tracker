package persistence;

import model.StudyTracker;
import java.io.*;


// Referenced from the demo given in phase 2
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo.git

//Represents a writer that writes studysession and saves it in JSON file
public class JsonWriter {


    //Represents a writer that writes JSON representation of study session to file
    public JsonWriter(String destination) {
        //stub
    }

    // MODIFIES: this
    // EFFECTS: opens writer; throws FileNotFoundException if destination file cannot
    // be opened for writing
    public void open() throws FileNotFoundException {
        //stub
    }

     // MODIFIES: this
    // EFFECTS: writes JSON representation of studytracker to file
    public void write(StudyTracker st) {
        //stub
    }

    // MODIFIES: this
    // EFFECTS: closes writer
    public void close() {
        //stub
    }

    // MODIFIES: this
    // EFFECTS: writes string to file
    private void saveToFile(String json) {
        //stub
    }
}
