package array_and_hashing;
/*
 * Problem: Group Anagrams (LeetCode #49)
 * Pattern: Arrays & Hashing (HashMap with Sorted String Key)
 *
 * Plain-English Logic:
 * 1. Create a HashMap ("boxes") where the Key is the sorted letters (box label)
 *    and the Value is a list of original words that share those letters.
 * 2. Loop through each word in the input array:
 *    - Break the word into characters, sort them alphabetically, and make a label string.
 *    - If this label does not have a box yet in our map, create a new empty list for it.
 *    - Drop the original word into that label's list.
 * 3. Return all the lists (boxes) stored inside the HashMap.
 *
 * Time Complexity: O(n * k log k) - n is total words, k is max word length (sorting each word).
 * Space Complexity: O(n * k) - We store every word inside the HashMap lists.
 */

import java.util.HashMap;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class GroupAnagrams {

    public static List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> boxes = new HashMap<>();
        for (String word : strs) {
            char[] letters = word.toCharArray();
            Arrays.sort(letters);

            String label = new String(letters);
            if (!boxes.containsKey(label)) {
                boxes.put(label, new ArrayList<>());
            }
            boxes.get(label).add(word);
        }
        return new ArrayList<>(boxes.values());
    }

    public static void main(String[] args) {
        String[] words = {"eat", "tan", "tea", "ate", "nat", "bat"};
        System.out.println("Grouped anagram: " + groupAnagrams(words));
    }
}
