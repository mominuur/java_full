package module12_strings;

/**
 * Module 12 - Strings: Challenge
 *
 * <p>Five string-manipulation tasks to complete. Each method has a clear
 * specification in its Javadoc. Implement the body where indicated, then
 * run {@code main} to verify your output against the expected results.</p>
 *
 * <p>Tasks:
 * <ol>
 *   <li>{@link #isPalindrome(String)}   — detect palindromes</li>
 *   <li>{@link #countWords(String)}     — count words in a sentence</li>
 *   <li>{@link #reverseWords(String)}   — reverse word order</li>
 *   <li>{@link #caesarCipher(String, int)} — encrypt with Caesar cipher</li>
 *   <li>{@link #longestWord(String)}    — find the longest word</li>
 * </ol>
 *
 * <p>The full solution is at the bottom of this file, commented out.
 * Attempt each task before reading it.</p>
 *
 * @author  LearningApp - Module 12
 * @version 1.0
 * @since   Java 21
 */
public class Challenge {

    public static void main(String[] args) {

        System.out.println("=".repeat(55));
        System.out.println("  MODULE 12 - STRINGS: CHALLENGE");
        System.out.println("=".repeat(55));

        // ---------------------------------------------------------------
        // TASK 1 — isPalindrome
        // ---------------------------------------------------------------
        System.out.println("\n--- Task 1: isPalindrome ---");
        // TODO: implement isPalindrome, then uncomment the lines below
        // System.out.println("\"racecar\"  -> " + isPalindrome("racecar"));   // true
        // System.out.println("\"hello\"    -> " + isPalindrome("hello"));     // false
        // System.out.println("\"A man a plan a canal Panama\" -> "
        //         + isPalindrome("A man a plan a canal Panama"));             // true
        // System.out.println("\"\"         -> " + isPalindrome(""));          // true

        // ---------------------------------------------------------------
        // TASK 2 — countWords
        // ---------------------------------------------------------------
        System.out.println("\n--- Task 2: countWords ---");
        // TODO: implement countWords, then uncomment the lines below
        // System.out.println("\"Hello World\"       -> " + countWords("Hello World"));       // 2
        // System.out.println("\"  spaces   here  \" -> " + countWords("  spaces   here  ")); // 2
        // System.out.println("\"\"                  -> " + countWords(""));                  // 0
        // System.out.println("\"one\"               -> " + countWords("one"));               // 1

        // ---------------------------------------------------------------
        // TASK 3 — reverseWords
        // ---------------------------------------------------------------
        System.out.println("\n--- Task 3: reverseWords ---");
        // TODO: implement reverseWords, then uncomment the lines below
        // System.out.println("\"Hello World\"           -> \""
        //         + reverseWords("Hello World") + "\"");                      // "World Hello"
        // System.out.println("\"Java is fun\"           -> \""
        //         + reverseWords("Java is fun") + "\"");                      // "fun is Java"
        // System.out.println("\"  extra   spaces  \"    -> \""
        //         + reverseWords("  extra   spaces  ") + "\"");               // "spaces extra"

        // ---------------------------------------------------------------
        // TASK 4 — caesarCipher
        // ---------------------------------------------------------------
        System.out.println("\n--- Task 4: caesarCipher ---");
        // TODO: implement caesarCipher, then uncomment the lines below
        // System.out.println("\"Hello\", shift 3  -> \"" + caesarCipher("Hello", 3) + "\"");   // "Khoor"
        // System.out.println("\"Khoor\", shift -3 -> \"" + caesarCipher("Khoor", -3) + "\"");  // "Hello"
        // System.out.println("\"xyz\",   shift 3  -> \"" + caesarCipher("xyz", 3) + "\"");     // "abc"
        // System.out.println("\"Hello, World!\", shift 13 -> \""
        //         + caesarCipher("Hello, World!", 13) + "\"");                // "Uryyb, Jbeyq!"

        // ---------------------------------------------------------------
        // TASK 5 — longestWord
        // ---------------------------------------------------------------
        System.out.println("\n--- Task 5: longestWord ---");
        // TODO: implement longestWord, then uncomment the lines below
        // System.out.println("\"The quick brown fox\" -> \""
        //         + longestWord("The quick brown fox") + "\"");               // "quick" or "brown"
        // System.out.println("\"Java\"               -> \""
        //         + longestWord("Java") + "\"");                              // "Java"
        // System.out.println("\"\"                   -> \""
        //         + longestWord("") + "\"");                                  // ""

        System.out.println("\n" + "=".repeat(55));
        System.out.println("  Implement each method, then uncomment the test lines.");
        System.out.println("=".repeat(55));
    }

    // =========================================================================
    // TASK 1 — isPalindrome
    // =========================================================================

    /**
     * Returns {@code true} if the given string reads the same forwards and
     * backwards, ignoring case and all non-letter characters.
     *
     * <p>Examples:
     * <pre>
     *   isPalindrome("racecar")                    -> true
     *   isPalindrome("hello")                      -> false
     *   isPalindrome("A man a plan a canal Panama") -> true
     *   isPalindrome("")                            -> true
     * </pre>
     *
     * <p>Hint: strip non-letters, convert to lowercase, then compare the
     * string with its reverse (StringBuilder.reverse() is your friend).
     *
     * @param s the input string (may be null-free but can be empty)
     * @return {@code true} if {@code s} is a palindrome
     */
    static boolean isPalindrome(String s) {
        // TODO: implement this method
        return false; // placeholder
    }

    // =========================================================================
    // TASK 2 — countWords
    // =========================================================================

    /**
     * Counts the number of words in a sentence.
     *
     * <p>A word is a maximal sequence of non-whitespace characters.
     * Leading, trailing, and multiple internal spaces are handled correctly.
     *
     * <p>Examples:
     * <pre>
     *   countWords("Hello World")       -> 2
     *   countWords("  spaces   here  ") -> 2
     *   countWords("")                  -> 0
     *   countWords("one")               -> 1
     * </pre>
     *
     * <p>Hint: {@code trim()} then {@code split("\\s+")} — but watch out for
     * the empty-string edge case.
     *
     * @param sentence the input sentence
     * @return the number of words, or 0 if the sentence is blank
     */
    static int countWords(String sentence) {
        // TODO: implement this method
        return 0; // placeholder
    }

    // =========================================================================
    // TASK 3 — reverseWords
    // =========================================================================

    /**
     * Reverses the order of words in a sentence.
     *
     * <p>Extra whitespace between words and at the edges is collapsed to a
     * single space in the output.
     *
     * <p>Examples:
     * <pre>
     *   reverseWords("Hello World")         -> "World Hello"
     *   reverseWords("Java is fun")         -> "fun is Java"
     *   reverseWords("  extra   spaces  ")  -> "spaces extra"
     * </pre>
     *
     * <p>Hint: split on {@code "\\s+"}, reverse the resulting array, then
     * {@code String.join(" ", ...)} the pieces back together.
     *
     * @param sentence the input sentence
     * @return the sentence with word order reversed, extra spaces collapsed
     */
    static String reverseWords(String sentence) {
        // TODO: implement this method
        return ""; // placeholder
    }

    // =========================================================================
    // TASK 4 — caesarCipher
    // =========================================================================

    /**
     * Encrypts (or decrypts) text using the Caesar cipher.
     *
     * <p>Each letter is shifted by {@code shift} positions in the alphabet,
     * wrapping around at Z/z. Non-letter characters are left unchanged.
     * Case is preserved.
     *
     * <p>Examples:
     * <pre>
     *   caesarCipher("Hello", 3)         -> "Khoor"
     *   caesarCipher("Khoor", -3)        -> "Hello"
     *   caesarCipher("xyz", 3)           -> "abc"
     *   caesarCipher("Hello, World!", 13) -> "Uryyb, Jbeyq!"
     * </pre>
     *
     * <p>Hint: for each character, check if it is a letter, determine its
     * base ('A' or 'a'), compute {@code (ch - base + shift % 26 + 26) % 26},
     * then add the base back.
     *
     * @param text  the plaintext (or ciphertext) to process
     * @param shift the number of positions to shift (positive = encrypt,
     *              negative = decrypt); any integer value is valid
     * @return the transformed string
     */
    static String caesarCipher(String text, int shift) {
        // TODO: implement this method
        return ""; // placeholder
    }

    // =========================================================================
    // TASK 5 — longestWord
    // =========================================================================

    /**
     * Finds the longest word in a sentence.
     *
     * <p>If multiple words share the maximum length, returns the first one.
     * Returns an empty string if the input is blank.
     *
     * <p>Examples:
     * <pre>
     *   longestWord("The quick brown fox") -> "quick"  (or "brown" — both length 5)
     *   longestWord("Java")                -> "Java"
     *   longestWord("")                    -> ""
     * </pre>
     *
     * <p>Hint: split on whitespace, iterate, track the longest seen so far.
     *
     * @param sentence the input sentence
     * @return the longest word, or {@code ""} if the sentence is blank
     */
    static String longestWord(String sentence) {
        // TODO: implement this method
        return ""; // placeholder
    }
}


// =============================================================================
// SOLUTION — Read only after attempting the challenge yourself!
// =============================================================================
//
// package module12_strings;
//
// public class ChallengeSolution {
//
//     public static void main(String[] args) {
//
//         System.out.println("=".repeat(55));
//         System.out.println("  MODULE 12 - STRINGS: CHALLENGE SOLUTION");
//         System.out.println("=".repeat(55));
//
//         // Task 1
//         System.out.println("\n--- Task 1: isPalindrome ---");
//         System.out.println("\"racecar\"  -> " + isPalindrome("racecar"));
//         System.out.println("\"hello\"    -> " + isPalindrome("hello"));
//         System.out.println("\"A man a plan a canal Panama\" -> "
//                 + isPalindrome("A man a plan a canal Panama"));
//         System.out.println("\"\"         -> " + isPalindrome(""));
//
//         // Task 2
//         System.out.println("\n--- Task 2: countWords ---");
//         System.out.println("\"Hello World\"       -> " + countWords("Hello World"));
//         System.out.println("\"  spaces   here  \" -> " + countWords("  spaces   here  "));
//         System.out.println("\"\"                  -> " + countWords(""));
//         System.out.println("\"one\"               -> " + countWords("one"));
//
//         // Task 3
//         System.out.println("\n--- Task 3: reverseWords ---");
//         System.out.println("\"Hello World\"        -> \"" + reverseWords("Hello World") + "\"");
//         System.out.println("\"Java is fun\"        -> \"" + reverseWords("Java is fun") + "\"");
//         System.out.println("\"  extra   spaces  \" -> \"" + reverseWords("  extra   spaces  ") + "\"");
//
//         // Task 4
//         System.out.println("\n--- Task 4: caesarCipher ---");
//         System.out.println("\"Hello\", shift 3   -> \"" + caesarCipher("Hello", 3) + "\"");
//         System.out.println("\"Khoor\", shift -3  -> \"" + caesarCipher("Khoor", -3) + "\"");
//         System.out.println("\"xyz\",   shift 3   -> \"" + caesarCipher("xyz", 3) + "\"");
//         System.out.println("\"Hello, World!\", shift 13 -> \""
//                 + caesarCipher("Hello, World!", 13) + "\"");
//
//         // Task 5
//         System.out.println("\n--- Task 5: longestWord ---");
//         System.out.println("\"The quick brown fox\" -> \"" + longestWord("The quick brown fox") + "\"");
//         System.out.println("\"Java\"               -> \"" + longestWord("Java") + "\"");
//         System.out.println("\"\"                   -> \"" + longestWord("") + "\"");
//     }
//
//     // -------------------------------------------------------------------------
//     // SOLUTION 1 — isPalindrome
//     // -------------------------------------------------------------------------
//     // Strip every character that is not a letter, convert to lowercase,
//     // then compare the cleaned string with its reverse.
//     // StringBuilder.reverse() handles the reversal in O(n) time.
//     // -------------------------------------------------------------------------
//     static boolean isPalindrome(String s) {
//         // Keep only letters and convert to lowercase
//         String cleaned = s.replaceAll("[^a-zA-Z]", "").toLowerCase();
//         // Reverse using StringBuilder
//         String reversed = new StringBuilder(cleaned).reverse().toString();
//         return cleaned.equals(reversed);
//     }
//
//     // -------------------------------------------------------------------------
//     // SOLUTION 2 — countWords
//     // -------------------------------------------------------------------------
//     // trim() removes leading/trailing whitespace.
//     // An empty string after trim means zero words — handle this first to avoid
//     // split("\\s+") returning a one-element array containing "".
//     // split("\\s+") then splits on any run of whitespace, giving one token per word.
//     // -------------------------------------------------------------------------
//     static int countWords(String sentence) {
//         String trimmed = sentence.trim();
//         if (trimmed.isEmpty()) {
//             return 0;
//         }
//         return trimmed.split("\\s+").length;
//     }
//
//     // -------------------------------------------------------------------------
//     // SOLUTION 3 — reverseWords
//     // -------------------------------------------------------------------------
//     // trim() collapses edge whitespace.
//     // split("\\s+") handles multiple internal spaces.
//     // Iterate the array backwards and join with a single space.
//     // -------------------------------------------------------------------------
//     static String reverseWords(String sentence) {
//         String trimmed = sentence.trim();
//         if (trimmed.isEmpty()) {
//             return "";
//         }
//         String[] words = trimmed.split("\\s+");
//         StringBuilder sb = new StringBuilder();
//         for (int i = words.length - 1; i >= 0; i--) {
//             sb.append(words[i]);
//             if (i > 0) sb.append(' ');
//         }
//         return sb.toString();
//     }
//
//     // -------------------------------------------------------------------------
//     // SOLUTION 4 — caesarCipher
//     // -------------------------------------------------------------------------
//     // For each character:
//     //   - If it is a letter, determine its alphabet base ('A' for uppercase,
//     //     'a' for lowercase).
//     //   - Normalise shift into [0, 25] with (shift % 26 + 26) % 26 to handle
//     //     negative shifts correctly.
//     //   - Shift within the 26-letter alphabet using modular arithmetic.
//     //   - Non-letters pass through unchanged.
//     // -------------------------------------------------------------------------
//     static String caesarCipher(String text, int shift) {
//         int normalised = ((shift % 26) + 26) % 26; // always in [0, 25]
//         StringBuilder sb = new StringBuilder(text.length());
//         for (char ch : text.toCharArray()) {
//             if (Character.isLetter(ch)) {
//                 char base = Character.isUpperCase(ch) ? 'A' : 'a';
//                 sb.append((char) (base + (ch - base + normalised) % 26));
//             } else {
//                 sb.append(ch);
//             }
//         }
//         return sb.toString();
//     }
//
//     // -------------------------------------------------------------------------
//     // SOLUTION 5 — longestWord
//     // -------------------------------------------------------------------------
//     // Split on whitespace, then do a single linear scan keeping track of the
//     // longest word seen so far. Returns the first word of maximum length when
//     // there are ties.
//     // -------------------------------------------------------------------------
//     static String longestWord(String sentence) {
//         String trimmed = sentence.trim();
//         if (trimmed.isEmpty()) {
//             return "";
//         }
//         String[] words = trimmed.split("\\s+");
//         String longest = "";
//         for (String word : words) {
//             if (word.length() > longest.length()) {
//                 longest = word;
//             }
//         }
//         return longest;
//     }
// }
