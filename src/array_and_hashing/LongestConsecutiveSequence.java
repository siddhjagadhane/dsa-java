package array_and_hashing;

/*
 * Problem: Longest Consecutive Sequence (LeetCode #128)
 * Pattern: Arrays & Hashing (HashSet Sequence-Starter Detection)
 *
 * Plain-English Logic:
 * 1. Put all numbers from nums into a HashSet for instant O(1) lookup and duplicate removal.
 * 2. Loop through each unique number in the set:
 *    - Check if (num - 1) is NOT in the set. If true, 'num' is the start of a chain.
 *    - Count forward (num + 1, num + 2, ...) using a while loop while the next number exists.
 *    - Update 'longest' if this chain is bigger than our previous best.
 * 3. Return 'longest'.
 *
 * Time Complexity: O(n) - Each number is visited at most twice (once in outer loop, once in inner while).
 * Space Complexity: O(n) - To store all unique numbers inside the HashSet.
 */

import java.util.HashSet;
import java.util.Set;

public class LongestConsecutiveSequence {
    public static int longestConsecutive(int[] nums) {
        Set<Integer> numSet = new HashSet<>();
        for (int num : nums) {
            numSet.add(num);
        }
        int longest = 0;
        for (int num : numSet) {
            if (!numSet.contains(num - 1)) {
                int currentNum = num;
                int currentStreak = 1;

                while (numSet.contains(currentNum + 1)) {
                    currentNum++;
                    currentStreak++;
                }
                longest = Math.max(longest, currentStreak);
            }

        }
        return longest;
    }

    public static void main(String[] args) {
        int[] nums = {100, 4, 200, 1, 3, 2};
        System.out.println("Longest consecutive length: " + longestConsecutive(nums));
    }
}
