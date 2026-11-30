package com.gowri.code;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * Demonstrates parsing a date string into a LocalDate
 * using Java 8 Date and Time API.
 *
 * <p>
 * DateTimeFormatter is used to define the expected date pattern,
 * and LocalDate.parse() converts the input string into a date object.
 * </p>
 *
 * @author NaveenWodeyar
 * @since 30-Nov-2026
 */
public class DateParser {

    /**
     * Main method to demonstrate date parsing.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {

        // Input date in dd-MM-yyyy format.
        String dateString = "30-11-2026";

        // Define the expected date format.
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy");

        try {

            // Parse String into LocalDate.
            LocalDate parsedDate =
                    LocalDate.parse(dateString, formatter);

            // Display parsed date.
            System.out.println("Input Date  : " + dateString);
            System.out.println("Parsed Date : " + parsedDate);

        } catch (DateTimeParseException e) {

            // Handle invalid date format or invalid date values.
            System.out.println("Invalid date: " + dateString);
            System.out.println("Error: " + e.getMessage());
        }
    }
}
