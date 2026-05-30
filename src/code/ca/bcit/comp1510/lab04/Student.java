package ca.bcit.comp1510.lab04;

/**
 * The Student class represents a student with basic academic information:
 * first name, last name, year of birth, student number, and GPA.
 * Demonstrates encapsulation, constructors, and accessors/mutators.
 * 
 * @author Abdullah Munawar
 * @version 1.0
 */
public class Student {
    /** First name of the student. */
    private String firstName;

    /** Last name of the student. */
    private String lastName;

    /** Year of birth of the student. */
    private int yearOfBirth;

    /** Student number. */
    private String studentNumber;

    /** Grade Point Average (GPA). */
    private int gpa;

    /**
     * Constructs a Student with the given details.
     * 
     * @param firstName student's first name
     * @param lastName student's last name
     * @param yearOfBirth student's year of birth
     * @param studentNumber student's number
     * @param gpa student's GPA
     */
    public Student(String firstName, String lastName, int yearOfBirth, 
                   String studentNumber, int gpa) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.yearOfBirth = yearOfBirth;
        this.studentNumber = studentNumber;
        this.gpa = gpa;
    }

    // -------- Accessors (getters) --------

    /**
     * Gets the student's first name.
     * 
     * @return the first name
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * Gets the student's last name.
     * 
     * @return the last name
     */
    public String getLastName() {
        return lastName;
    }

    /**
     * Gets the student's year of birth.
     * 
     * @return the year of birth
     */
    public int getBirthYear() {
        return yearOfBirth;
    }

    /**
     * Gets the student's number.
     * 
     * @return the student number
     */
    public String getStudentNumber() {
        return studentNumber;
    }

    /**
     * Gets the student's GPA.
     * 
     * @return the GPA
     */
    public int getGradeAverage() {
        return gpa;
    }

    // -------- Mutators (setters) --------

    /**
     * Sets the student's first name.
     * 
     * @param firstName the new first name
     */
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    /**
     * Sets the student's last name.
     * 
     * @param lastName the new last name
     */
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    /**
     * Sets the student's year of birth.
     * 
     * @param birthYear the new year of birth
     */
    public void setBirthYear(int birthYear) {
        this.yearOfBirth = birthYear;
    }

    /**
     * Sets the student's number.
     * 
     * @param studentNumber the new student number
     */
    public void setStudentNumber(String studentNumber) {
        this.studentNumber = studentNumber;
    }

    /**
     * Sets the student's GPA.
     * 
     * @param gradeAverage the new GPA
     */
    public void setGradeAverage(int gradeAverage) {
        this.gpa = gradeAverage;
    }

    /**
     * Returns a string representation of the Student.
     * 
     * @return concatenation of all student info
     */
    @Override
    public String toString() {
        return firstName + " " + lastName + " " + yearOfBirth
                + " " + studentNumber + " " + gpa;
    }
}
