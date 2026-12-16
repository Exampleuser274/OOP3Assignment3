package implementations;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import utilities.Iterator;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/**
 * Tracks errors from log files and generates reports based
 * on the supplied command-line arguments.
 */
public class Tracker {

    /**
     * Processes the supplied log file and generates a report.
     *
     * @param args the command-line arguments
     */
	public static void main(String[] args) {

	    // Run the application and display an error if something goes wrong.
	    try {
	        runApplication(args);
	    } catch (IllegalArgumentException | IOException e) {
	        System.err.println("Error: " + e.getMessage());
	        System.err.println(
	            "Usage: java -jar Tracker.jar "
	            + "<input.txt> -pf/-pl/-po [-f<output.txt>]"
	        );
	    }
	}

	/**
	 * Checks that the supplied arguments are valid.
	 *
	 * @param args the command-line arguments
	 * @throws IllegalArgumentException if the arguments are invalid
	 */
	private static void validateArguments(String[] args) {

	    // Check the number of arguments supplied.
	    if (args.length < 2 || args.length > 3) {
	        throw new IllegalArgumentException(
	                "Incorrect number of arguments.");
	    }

	    // Check the report option.
	    if (!args[1].equals("-pf") &&
	        !args[1].equals("-pl") &&
	        !args[1].equals("-po")) {

	        throw new IllegalArgumentException(
	                "Invalid report option.");
	    }

	    // Check the optional output file argument.
	    if (args.length == 3) {
	        if (!args[2].startsWith("-f") || args[2].length() <= 2) {

	            throw new IllegalArgumentException(
	                    "Invalid output file argument.");
	        }
	    }
	}
    
	/**
	 * Runs the application by processing the supplied log file
	 * and generating the requested report.
	 *
	 * @param args the command-line arguments
	 * @throws IOException if an error occurs while accessing a file
	 * @throws IllegalArgumentException if the arguments are invalid
	 */
    private static void runApplication(String[] args) throws IOException {

        // Validate the supplied arguments.
        validateArguments(args);

        // Retrieve the arguments in the order required by the assignment.
        // The output filename is null unless the optional -f argument is supplied.
        String inputFile = args[0];
        String reportType = args[1];
        String outputFile = null;

        // Extract the optional output filename.
        if (args.length == 3) {
            outputFile = args[2].substring(2);
        }

        // Load the existing repository or create a new BST.
        BSTree tree = loadRepository();


        // Process the supplied log file.
        BSTConstruction construction = new BSTConstruction(tree);
        construction.processFile(inputFile);

        // Save the updated BST to the repository.
        saveRepository(tree);

        // Generate and output the requested report.
        String report = generateReport(tree, reportType);
        outputReport(report, outputFile);
    }
    
    /**
     * Loads the existing BST from the repository file.
     * Creates a new BST if the repository does not exist.
     *
     * @return the loaded or newly created BST
     * @throws IOException if the repository cannot be loaded
     */
    private static BSTree loadRepository() throws IOException {
        File repository = new File("repository.ser");

        if (!repository.exists()) {
            return new BSTree();
        }

        try (ObjectInputStream input =
                new ObjectInputStream(new FileInputStream(repository))) {

            return (BSTree) input.readObject();

        } catch (ClassNotFoundException e) {
            throw new IOException("Unable to load repository.", e);
        }
    }

    /**
     * Saves the updated BST to the repository file.
     *
     * @param tree the BST to be saved
     * @throws IOException if the repository cannot be saved
     */
    private static void saveRepository(BSTree tree) throws IOException {
        try (ObjectOutputStream output =
                new ObjectOutputStream(new FileOutputStream("repository.ser"))) {

            output.writeObject(tree);
        }
    }

    /**
     * Generates a report using the requested traversal order.
     *
     * @param tree the BST containing the error codes
     * @param reportType the requested report option
     * @return the generated report
     */
    private static String generateReport(BSTree tree, String reportType) {

        Iterator iterator;
        StringBuilder report = new StringBuilder();

        // Select the iterator based on the report option.
        if (reportType.equals("-pf")) {
            iterator = tree.inorderIterator();

        } else if (reportType.equals("-pl")) {
            iterator = tree.preorderIterator();

        } else {
            iterator = tree.postorderIterator();
        }

        // Traverse the BST and retrieve each node's metadata.
        while (iterator.hasNext()) {

            String errorCode = iterator.next();
            BSTreeNode node = tree.search(errorCode);
            Metadata metadata = node.getMetadata();

            report.append("Error Code: " + errorCode + "\n");

            // Display each file containing the error.
            for (String fileName : metadata.getFilenames()) {

                report.append("File: " + fileName + "\n");

                // Include line numbers for -pl and -po.
                if (reportType.equals("-pl") ||
                    reportType.equals("-po")) {

                    report.append("Lines: "
                            + metadata.getLineNumbers(fileName) + "\n");
                }
            }

            // Include the frequency for -po.
            if (reportType.equals("-po")) {
                report.append("Frequency: "
                        + metadata.getFrequency() + "\n");
            }

            report.append("\n");
        }

        return report.toString();
    }

    /**
     * Displays the report in the console or writes it to a file.
     *
     * @param report the generated report
     * @param outputFile the output filename, or null for console output
     * @throws FileNotFoundException if the output file cannot be opened
     */
    private static void outputReport(String report, String outputFile)
            throws FileNotFoundException {

        // Print to the console if no output file was supplied.
        if (outputFile == null) {
            System.out.print(report);

        } else {

            // Write the report to the specified file.
            PrintWriter writer = new PrintWriter(outputFile);
            writer.print(report);
            writer.close();

            System.out.println("Report saved to: " + outputFile);
        }
    }
}