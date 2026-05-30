package ca.bcit.comp1510.lab04;

/**
 * Represents a multi-sided die with faces showing values
 * between 1 and the maximum number of sides.
 * 
 * @author Lewis & Loftus 9e
 * @author BCIT
 * @author Abdullah Munawar
 * @version 2025
 */
public class MultiDie {
    /** Maximum face value (number of sides). */
    private final int max;

    /** Current value showing on the die. */
    private int faceValue;

    /**
     * Constructs a MultiDie with the given number of sides.
     * Initializes faceValue by rolling once.
     * 
     * @param numSides number of sides on the die
     */
    // faceValue is initialized here
    public MultiDie(int numSides) {
        max = numSides;
        roll();
    }

    /**
     * Rolls this MultiDie and returns the result.
     * 
     * @return the new face value
     */
    public int roll() {
        faceValue = (int) (Math.random() * max) + 1;
        return faceValue;
    }

    /**
     * Sets the face value of this MultiDie.
     * Should usually be between 1 and max.
     * 
     * @param value desired face value
     */
    public void setFaceValue(int value) {
        faceValue = value;
    }

    /**
     * Returns the current face value.
     * 
     * @return face value as int
     */
    public int getFaceValue() {
        return faceValue;
    }

    /**
     * Returns a String representation of this MultiDie.
     * 
     * @return face value as String
     */
    @Override
    public String toString() {
        return Integer.toString(faceValue);
    }
}

/*
 * Lab Questions:
 * 1. No, because max is final and set only in the constructor. 
 * 2. A getter could be useful, but no setter (final prevents reassignment). 
 * 3. Because the number of sides shouldn�t change once a die is created. 
 * 4. A MultiDie represents a fixed physical die; its sides don�t change. 
 * 5. Yes, each object can have a different number of sides. 
 * 6. No, because a die has behavior (roll) in addition to just data.
 */
