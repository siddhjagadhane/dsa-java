/*
 * Problem: Valid Anagram (LeetCode #242)
 * Pattern: Arrays & Hashing (Frequency Array)
 *
 * Plain-English Logic:
 * 1. Check lengths first: if s and t have different lengths, return false immediately.
 * 2. Create a 26-slot scorecard (int[26]) for letters 'a' to 'z'.
 * 3. Loop through both strings: add +1 for each letter in s, and subtract -1 for each letter in t.
 * 4. Check the scorecard: if every slot equals 0, return true; otherwise return false.
 *
 * Time Complexity: O(n) - We scan both strings of length n once, plus a fixed 26-step check.
 * Space Complexity: O(1) - The scorecard array is always size 26 regardless of input length.
 */
package array_and_hashing;

public class ValidAnagram {
    public static boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        int[] count = new int[26];
        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++;
            count[t.charAt(i) - 'a']--;
        }
        for (int c : count) {
            if (c != 0) {
                return false;
            }
        }
        return true;
    }


    public static void main(String[] args) {
        System.out.println("Test 1 (expected true): " + isAnagram("anagram", "nagaram"));
        System.out.println("Test 2 (expected false): " + isAnagram("rat", "car"));
        System.out.println("Test 3 (expected false): " + isAnagram("ab", "abc"));

    }
}