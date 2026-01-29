import java.util.Arrays;

/**
 * StepTracker
 *
 * A simple class to model daily step counts over a fixed number of days.
 * This is a typical AP FRQ "classes" problem: implement fields and several methods
 * to update and query step data.
 *
 * Implementation details:
 * - Constructor takes numberOfDays and initializes an int[] to hold steps for each day.
 * - setSteps(dayIndex, steps) stores steps for a specific day (0-based index).
 * - addSteps(dayIndex, stepsToAdd) increments steps for a specific day.
 * - getTotalSteps() returns sum across all days.
 * - getMaxSteps() returns the maximum steps recorded on any single day.
 * - getDaysAbove(threshold) returns count of days with steps strictly > threshold.
 * - getAverageSteps() returns double average across stored days (0.0 if no days).
 *
 * Note: This file intentionally contains no main method (per instructions).
 */
public class StepTracker {
    private final int[] steps; // steps[i] stores the steps for day i (0-based)
    private final int numberOfDays;

    /**
     * Constructs a StepTracker for exactly numberOfDays days.
     * All values initially 0.
     *
     * @param numberOfDays positive number of days to track
     */
    public StepTracker(int numberOfDays) {
        if (numberOfDays <= 0) {
            throw new IllegalArgumentException("numberOfDays must be > 0");
        }
        this.numberOfDays = numberOfDays;
        this.steps = new int[numberOfDays];
        Arrays.fill(this.steps, 0);
    }

    /**
     * Sets the steps for a particular day (0-based index).
     *
     * @param dayIndex day index, 0 <= dayIndex < numberOfDays
     * @param stepsForDay nonnegative step count for that day
     */
    public void setSteps(int dayIndex, int stepsForDay) {
        checkDayIndex(dayIndex);
        if (stepsForDay < 0) {
            throw new IllegalArgumentException("steps cannot be negative");
        }
        steps[dayIndex] = stepsForDay;
    }

    /**
     * Adds stepsToAdd to the existing steps for the day.
     *
     * @param dayIndex day index, 0 <= dayIndex < numberOfDays
     * @param stepsToAdd nonnegative added steps
     */
    public void addSteps(int dayIndex, int stepsToAdd) {
        checkDayIndex(dayIndex);
        if (stepsToAdd < 0) {
            throw new IllegalArgumentException("stepsToAdd cannot be negative");
        }
        long newVal = (long) steps[dayIndex] + stepsToAdd;
        if (newVal > Integer.MAX_VALUE) {
            // protect against overflow (practical safeguard)
            steps[dayIndex] = Integer.MAX_VALUE;
        } else {
            steps[dayIndex] += stepsToAdd;
        }
    }

    /**
     * Returns the total steps across all days.
     *
     * @return sum of steps
     */
    public int getTotalSteps() {
        long total = 0;
        for (int s : steps) {
            total += s;
        }
        if (total > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE; // clamp to int for safety
        }
        return (int) total;
    }

    /**
     * Returns the maximum steps recorded on any day.
     *
     * @return max steps (0 if all days zero)
     */
    public int getMaxSteps() {
        int max = 0;
        for (int s : steps) {
            if (s > max) {
                max = s;
            }
        }
        return max;
    }

    /**
     * Returns the number of days with steps strictly greater than threshold.
     *
     * @param threshold threshold to compare
     * @return count of days with steps > threshold
     */
    public int getDaysAbove(int threshold) {
        int count = 0;
        for (int s : steps) {
            if (s > threshold) {
                count++;
            }
        }
        return count;
    }

    public double getAverageSteps() {
        int total = getTotalSteps();
        return (double) total / numberOfDays;
    }
    private void checkDayIndex(int dayIndex) {
        if (dayIndex < 0 || dayIndex >= numberOfDays) {
            throw new IndexOutOfBoundsException("dayIndex out of range: " + dayIndex);
        }
    }
