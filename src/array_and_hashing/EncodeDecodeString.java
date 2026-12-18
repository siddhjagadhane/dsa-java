package array_and_hashing;
/*
 * Problem: Encode and Decode Strings (LeetCode #271)
 * Pattern: Arrays & Hashing / Strings (Length-Prefix Encoding)
 *
 * Plain-English Logic:
 * Encode:
 * 1. Create a StringBuilder.
 * 2. For each word, append: word.length() + "#" + word.
 * 3. Return the combined string.
 *
 * Decode:
 * 1. Create an empty result list and pointer i = 0.
 * 2. While i < s.length():
 *    - Move pointer j from i until s.charAt(j) == '#'.
 *    - Parse the number between i & j to get the word length.
 *    - Slice the word from (j + 1) to (j + 1 + length) and add to result.
 *    - Jump i straight to (j + 1 + length) for the next word.
 * 3. Return the result list.
 *
 * Time Complexity: O(n) - We read each character a small constant number of times.
 * Space Complexity: O(n) - To store the encoded string and decoded list.
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class EncodeDecodeString {
    public static String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for (String word : strs) {
            sb.append(word.length()).append('#').append(word);
        }
        return sb.toString();
    }

    public static List<String> decode(String s) {
        List<String> result = new ArrayList<>();
        int i = 0;
        while (i < s.length()) {
            int j = i;
            while (s.charAt(j) != '#') {
                j++;
            }
            int length = Integer.parseInt(s.substring(i, j));
            int wordStart = j + 1;
            int wordEnd = wordStart + length;
            result.add(s.substring(wordStart, wordEnd));

            i = wordEnd;
        }
        return result;

    }

    public static void main(String[] args) {
        List<String> input = Arrays.asList("hi#there", "bye", "");
        String encoded = encode(input);
        List<String> decoded = decode(encoded);
        System.out.println("Original: " + input);
        System.out.println("Encoded: " + encoded);
        System.out.println("Decoded: " + decoded);


    }
}
