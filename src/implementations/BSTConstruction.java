package implementations;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * Constructs a binary search tree using error codes read from log files.
 * Each unique error code is stored once in the tree.
 * Existing error codes are retrieved for metadata tracking.
 */
public class BSTConstruction {

    private BSTree tree;

    /**
     * Constructs a BSTConstruction object using the supplied BST.
     *
     * @param tree the binary search tree used to store error codes
     */
    public BSTConstruction(BSTree tree) {
        this.tree = tree;
    }

    /**
     * Reads a log file line by line
     * extracts error codes and records them in the BST.
     *
     * @param filePath the path to the log file
     * @throws FileNotFoundException if the log file cannot be opened
     */
    public void processFile(String filePath) throws FileNotFoundException {

        // Open the supplied log file.
        File file = new File(filePath);
        Scanner scanner = new Scanner(file);

        // Keep track of the current line number.
        int lineNumber = 0;

        // Read through the log file one line at a time.
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            lineNumber++;

            // Ignore empty lines.
            if (!line.trim().isEmpty()) {
                String errorCode = extractErrorCode(line);

                recordError(errorCode, file.getName(), lineNumber);
            }
        }

        // Close the scanner when finished.
        scanner.close();
    }

    /**
     * Extracts the error code from the beginning of a log entry.
     *
     * @param line the line read from the log file
     * @return the extracted error code
     */
    private String extractErrorCode(String line) {

        // Remove unnecessary space
        line = line.trim();

        // Find the first space in the line.
        int spaceIndex = line.indexOf(" ");

        // Return the error code before the first space.
        if (spaceIndex != -1) {
            return line.substring(0, spaceIndex);
        }

        return line;
    }

    /**
     * Searches the BST for an error code and adds it if it does not already exist.
     *
     * @param errorCode the error code extracted from the log
     * @param fileName the name of the log file
     * @param lineNumber the line where the error occurred
     */
    /**
     * Searches the BST for an error code and adds it if it does not
     * already exist. Records each occurrence in the node's metadata.
     *
     * @param errorCode the error code extracted from the log
     * @param fileName the name of the log file
     * @param lineNumber the line where the error occurred
     */
    private void recordError(String errorCode, String fileName,
            int lineNumber) {

        // Search the BST for the error code.
        BSTreeNode node = tree.search(errorCode);

        // Add the error code if it does not already exist.
        if (node == null) {
            tree.add(errorCode);
            node = tree.search(errorCode);
        }

        // Record the filename and line number in the node's metadata.
        node.getMetadata().addOccurrence(fileName, lineNumber);
    }
}