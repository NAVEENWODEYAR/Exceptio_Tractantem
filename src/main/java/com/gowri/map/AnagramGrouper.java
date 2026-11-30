package com.gowri.map;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * The {@code AnagramGrouper} class demonstrates how to group words
 * that are anagrams of each other using Java Collections and Streams-free
 * collection processing.
 *
 * <p>
 * Two words are considered anagrams if they contain exactly the same
 * characters with the same frequency, regardless of their order.
 * </p>
 *
 * <p>
 * This implementation uses a {@link HashMap} to group anagrams.
 * Each word is converted into a character array, sorted alphabetically,
 * and used as a key in the map. Words having the same sorted representation
 * are added to the same list.
 * </p>
 *
 * <p>
 * Example:
 * <pre>
 * Input:
 * ["eat", "tea", "tan", "ate", "nat", "bat"]
 *
 * Possible Output:
 * [eat, tea, ate]
 * [tan, nat]
 * [bat]
 * </pre>
 * </p>
 *
 * <p>
 * Time Complexity: O(n * k log k)
 * <br>
 * Space Complexity: O(n * k)
 * </p>
 *
 * @author NaveenWodeyar
 * @since 19-Nov-2026
 * @version 1.0
 */
public class AnagramGrouper {

    /**
     * The main method serves as the entry point of the application.
     *
     * <p>
     * It initializes an array of words, groups the anagrams using
     * their sorted character representation, and prints each group
     * to the console.
     *
     * </p>
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {

        // Input array containing words to be grouped into anagrams.
        String[] words = {
            "eat", "tea", "tan", "ate", "nat",
            "bat", "tac", "tic", "tat", "mom", "mam"
        };

        // Map to store anagram groups.
        // Key   : Sorted character representation of a word.
        // Value : List of words sharing the same sorted representation.
        Map<String, List<String>> anagramGroups = new HashMap<>();

        // Iterate through each word in the input array.
        for (String word : words) {

            // Convert the current word into a character array.
            char[] characters = word.toCharArray();

            // Sort the characters alphabetically.
            // Anagrams will produce the same sorted character sequence.
            Arrays.sort(characters);

            // Convert the sorted character array back into a String.
            // This string acts as the unique grouping key.
            String sortedWord = new String(characters);

            // Retrieve the existing list for this key.
            // If the key does not exist, create a new ArrayList.
            // Finally, add the original word to the corresponding group.
            anagramGroups
                .computeIfAbsent(
                    sortedWord,
                    key -> new ArrayList<>()
                )
                .add(word);
        }

        // Iterate through the map values and print each anagram group.
        // Each list represents a collection of words that are anagrams.
        for (List<String> group : anagramGroups.values()) {

            // Display the current anagram group.
            System.out.println(group);
        }
    }
}
