package ca.bcit.comp1510.lab04;

/**
 * Demonstrates the creation and use of the MultiDie class.
 * @author Lewis & Loftus 9e
 * @author BCIT
 * @author Abdullah Munawar
 * @version 2025
 */
public class RollingMultiDice {
    /** The number of sides for a standard six-sided die. */
    private static final int SIDES_SIX = 6;
    
    /** The number of sides for a twenty-sided die (D20). */
    private static final int SIDES_TWENTY = 20;
    
    /**
     * Driver program creates two MultiDie objects and rolls them.
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        final int newFace = 4;

        // Create two dice with different numbers of sides
        // regular 6-sided die
        MultiDie die1 = new MultiDie(SIDES_SIX);
        // 20-sided die
        MultiDie die2 = new MultiDie(SIDES_TWENTY);

        int sum;

        System.out.println("Die One (" + SIDES_SIX + " sides): "
                + die1.getFaceValue());
        System.out.println("Die Two (" + SIDES_TWENTY + " sides): "
                + die2.getFaceValue());

        // Roll both dice
        die1.roll();
        die2.roll();
        System.out.println("Die One: " + die1 + ", Die Two: " + die2);

        // Roll one, set other manually
        die1.roll();
        die2.setFaceValue(newFace);
        System.out.println("Die One: " + die1 + ", Die Two: " + die2);

        // Sum their face values
        sum = die1.getFaceValue() + die2.getFaceValue();
        System.out.println("Sum: " + sum);

        // Roll both again and sum
        sum = die1.roll() + die2.roll();
        System.out.println("Die One: " + die1 + ", Die Two: " + die2);
        System.out.println("New sum: " + sum);
    }
}
