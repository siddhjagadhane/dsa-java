/*
 * Problem: Contains Duplicate (LeetCode #217)
 * Pattern: Arrays & Hashing (HashSet)
 *
 * Plain-English Logic:
 * 1. Create an empty HashSet ("seen") to remember every number we walk past.
 * 2. Loop through the array one number at a time.
 * 3. Check if the current number is already inside "seen":
 *    - If yes, a duplicate exists -> return true immediately.
 *    - If no, add the number to "seen" and keep moving.
 * 4. If the loop finishes without finding a match -> return false.
 *
 * Time Complexity: O(n) - We scan the array once, and HashSet lookup is O(1).
 * Space Complexity: O(n) - In the worst case (all unique), we store all n numbers.
 */

package array_and_hashing;

import java.util.HashSet;
import java.util.Set;

public class ContainsDuplicate {
    public static boolean containsDuplicate(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        for (int num : nums) {
            if (seen.contains(num)) {
                return true;
            }
            seen.add(num);
        }
        return false;
    }

    public static void main(String[] args) {

        int[] test1 = {4, 2, 7, 2};
        int[] test2 = {1, 2, 3, 4};

        System.out.println("Test 1 (expected true): " + containsDuplicate(test1));
        System.out.println("Test 2 (expected false): " + containsDuplicate(test2));
    }
}
