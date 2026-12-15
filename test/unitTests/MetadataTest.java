package unitTests;

import static org.junit.Assert.*;

import java.util.Arrays;
import java.util.Collections;

import org.junit.Before;
import org.junit.Test;

import implementations.Metadata;

public class MetadataTest {
    private Metadata metadata;

    /**
     * Initializes a new Metadata object before each test.
     */
    @Before
    public void setUp() {
        metadata = new Metadata();
    }

    /**
     * Tests whether an occurrence is correctly recorded with its filename and line number.
     * Also verifies that the frequency increases to one.
     */
    @Test
    public void testAddOccurrence() {
        metadata.addOccurrence("log1.txt", 3);

        assertEquals(Arrays.asList("log1.txt"), metadata.getFilenames());
        assertEquals(Arrays.asList(3), metadata.getLineNumbers("log1.txt"));
        assertEquals(1, metadata.getFrequency());
    }

    /**
     * Tests whether multiple occurrences in the same file are recorded correctly.
     * Verifies that all line numbers are stored and the frequency is accurate.
     */
    @Test
    public void testMultipleOccurrencesInSameFile() {
        metadata.addOccurrence("log1.txt", 3);
        metadata.addOccurrence("log1.txt", 8);
        metadata.addOccurrence("log1.txt", 15);

        assertEquals(Arrays.asList(3, 8, 15),
                     metadata.getLineNumbers("log1.txt"));

        assertEquals(3, metadata.getFrequency());
    }

    /**
     * Tests whether occurrences across multiple log files are recorded correctly.
     * Verifies that all filenames are returned and the total frequency is accurate.
     */
    @Test
    public void testOccurrencesAcrossMultipleFiles() {
        metadata.addOccurrence("log1.txt", 3);
        metadata.addOccurrence("log1.txt", 8);
        metadata.addOccurrence("log2.txt", 4);
        metadata.addOccurrence("log3.txt", 12);

        assertEquals(
            Arrays.asList("log1.txt", "log2.txt", "log3.txt"),
            metadata.getFilenames()
        );

        assertEquals(4, metadata.getFrequency());
    }

    /**
     * Tests whether line numbers are correctly associated with their respective files.
     * Ensures that occurrences from different files are kept separate.
     */
    @Test
    public void testGetLineNumbersForDifferentFiles() {
        metadata.addOccurrence("log1.txt", 2);
        metadata.addOccurrence("log1.txt", 5);
        metadata.addOccurrence("log2.txt", 9);

        assertEquals(Arrays.asList(2, 5),
                     metadata.getLineNumbers("log1.txt"));

        assertEquals(Arrays.asList(9),
                     metadata.getLineNumbers("log2.txt"));
    }

    /**
     * Tests the result when requesting line numbers for an unknown file.
     * An empty list should be returned when the filename does not exist.
     */
    @Test
    public void testGetLineNumbersForUnknownFile() {
        assertEquals(Collections.emptyList(),
                     metadata.getLineNumbers("unknown.txt"));
    }

    /**
     * Tests the initial state of an empty Metadata object.
     * Verifies that there are no filenames and the frequency is zero.
     */
    @Test
    public void testEmptyMetadata() {
        assertTrue(metadata.getFilenames().isEmpty());
        assertEquals(0, metadata.getFrequency());
    }

    /**
     * Tests whether an empty filename is rejected.
     * An IllegalArgumentException should be thrown.
     */
    @Test(expected = IllegalArgumentException.class)
    public void testEmptyFilename() {
        metadata.addOccurrence("", 3);
    }

    /**
     * Tests whether a filename containing only whitespace is rejected.
     * An IllegalArgumentException should be thrown.
     */
    @Test(expected = IllegalArgumentException.class)
    public void testBlankFilename() {
        metadata.addOccurrence("   ", 3);
    }

    /**
     * Tests whether a null filename is rejected.
     * An IllegalArgumentException should be thrown.
     */
    @Test(expected = IllegalArgumentException.class)
    public void testNullFilename() {
        metadata.addOccurrence(null, 3);
    }

    /**
     * Tests whether an invalid line number is rejected.
     * An IllegalArgumentException should be thrown for a line number below one.
     */
    @Test(expected = IllegalArgumentException.class)
    public void testInvalidLineNumber() {
        metadata.addOccurrence("log1.txt", 0);
    }

    /**
     * Tests whether getFilenames() returns a defensive copy.
     * Clearing the returned list should not modify the original metadata.
     */
    @Test
    public void testGetFilenamesReturnsCopy() {
        metadata.addOccurrence("log1.txt", 3);
        metadata.getFilenames().clear();

        assertEquals(Arrays.asList("log1.txt"), metadata.getFilenames());
    }

    /**
     * Tests whether getLineNumbers() returns a defensive copy.
     * Clearing the returned list should not modify the stored line numbers.
     */
    @Test
    public void testGetLineNumbersReturnsCopy() {
        metadata.addOccurrence("log1.txt", 3);
        metadata.getLineNumbers("log1.txt").clear();

        assertEquals(Arrays.asList(3),
                     metadata.getLineNumbers("log1.txt"));
    }
}