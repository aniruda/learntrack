package com.airtribe.learntrack.util;

/**
 * Generates unique, auto-incrementing IDs per entity type.
 * Counters are static because they must be shared across the whole application,
 * not tied to any one object.
 */
public final class IdGenerator {

    private static int studentIdCounter = 1000;
    private static int trainerIdCounter = 5000;
    private static int courseIdCounter = 100;
    private static int enrollmentIdCounter = 1;

    private IdGenerator() {
        // utility class: no instances
    }

    public static int getNextStudentId() {
        return ++studentIdCounter;
    }

    public static int getNextTrainerId() {
        return ++trainerIdCounter;
    }

    public static int getNextCourseId() {
        return ++courseIdCounter;
    }

    public static int getNextEnrollmentId() {
        return enrollmentIdCounter++;
    }
}
