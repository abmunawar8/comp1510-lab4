package ca.bcit.comp1510.lab04;

/**
 * Represents a person's full name (first, middle, last).
 * Demonstrates encapsulation and use of constructors with parameters.
 * 
 * @author Abdullah Munawar
 * @version 2025
 */
public class Name {
    /** First name. */
    private String first;

    /** Middle name. */
    private String middle;

    /** Last name. */
    private String last;

    /**
     * Constructs a Name object with first, middle, and last names.
     * 
     * @param first first name
     * @param middle middle name
     * @param last last name
     */
    public Name(String first, String middle, String last) {
        this.first = first;
        this.middle = middle;
        this.last = last;
    }

    /**
     * Gets the first name.
     * @return first name
     */
    public String getFirst() {
        return first;
    }

    /**
     * Gets the middle name.
     * @return middle name
     */
    public String getMiddle() {
        return middle;
    }

    /**
     * Gets the last name.
     * @return last name
     */
    public String getLast() {
        return last;
    }

    /**
     * Returns the full name as a single String.
     * @return concatenated name
     */
    @Override
    public String toString() {
        return first + " " + middle + " " + last;
    }
}
