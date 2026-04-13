package persistence;

import model.StudyTracker;

import org.json.JSONObject;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;


// Referenced from the demo given in phase 2
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo.git

//Represents a writer that writes studysession and saves it in JSON file
public class JsonWriter {

    private static final int TAB = 4;
    private PrintWriter writer;
    private String destination;

    //Represents a writer that writes JSON representation of study session to file
    public JsonWriter(String destination) {
        this.destination = destination;
    }

    // MODIFIES: this
    // EFFECTS: opens writer; throws FileNotFoundException if destination file cannot
    // be opened for writing
    public void open() throws FileNotFoundException {
        try {
            Path parent = Path.of(destination).toAbsolutePath().getParent();
            if (parent != null) {
                Files.createDirectories(parent);
            }
        } catch (IOException ignored) {
            // If we can't create directories, we'll fail below when opening the file.
        }
        writer = new PrintWriter(new File(destination));
    }

     // MODIFIES: this
    // EFFECTS: writes JSON representation of studytracker to file
    public void write(StudyTracker st) {
        JSONObject json = st.toJson();
        saveToFile(json.toString(TAB));
    }

    // MODIFIES: this
    // EFFECTS: closes writer
    public void close() {
        writer.close();
    }

    // MODIFIES: this
    // EFFECTS: writes string to file
    private void saveToFile(String json) {
        writer.print(json);
    }
}
