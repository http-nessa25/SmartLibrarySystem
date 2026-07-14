package utils;

public class IDGenerator {

    private static int bookCounter = 1;
    private static int userCounter = 1;

    // Generate Book IDs
    public static String generateBookID() {

        return String.format("BK%03d", bookCounter++);

    }

    // Generate User IDs
    public static String generateUserID() {

        return String.format("USR%03d", userCounter++);

    }

}