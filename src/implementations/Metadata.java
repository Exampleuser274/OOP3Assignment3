package implementations;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Stores metadata for a unique error code found in log files.
 *
 * Metadata includes the filenames where the error occurs,
 * the line numbers of each occurrence, and the total frequency.
 */
public class Metadata implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * Maps each filename to the line numbers where the error occurs.
     */
    private final Map<String, ArrayList<Integer>> occurrences;

    /**
     * Creates an empty Metadata object.
     */
    public Metadata() {
        occurrences = new LinkedHashMap<>();
    }

    /**
     * Records an occurrence of an error code in a log file.
     *
     * @param filename the name of the log file
     * @param lineNumber the line number where the error occurs
     */
    public void addOccurrence(String filename, int lineNumber) {

        if (filename == null || filename.isBlank()) {
            throw new IllegalArgumentException("Filename cannot be empty.");
        }

        if (lineNumber < 1) {
            throw new IllegalArgumentException("Line number must be positive.");
        }

        occurrences.computeIfAbsent(filename, key -> new ArrayList<>())
                   .add(lineNumber);
    }

    /**
     * Returns the filenames containing this error code.
     *
     * @return a list of filenames
     */
    public List<String> getFilenames() {
        return new ArrayList<>(occurrences.keySet());
    }

    /**
     * Returns the line numbers where the error occurs in a given file.
     *
     * @param filename the name of the log file
     * @return a list of line numbers, or an empty list if the file is not found
     */
    public List<Integer> getLineNumbers(String filename) {

        ArrayList<Integer> lines = occurrences.get(filename);

        if (lines == null) {
            return new ArrayList<>();
        }

        return new ArrayList<>(lines);
    }

    /**
     * Returns the total number of occurrences across all log files.
     *
     * @return the total frequency
     */
    public int getFrequency() {

        int frequency = 0;

        for (ArrayList<Integer> lines : occurrences.values()) {
            frequency += lines.size();
        }

        return frequency;
    }
}