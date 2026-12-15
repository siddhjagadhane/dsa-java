/*
 * Problem: Two Sum (LeetCode #1)
 * Pattern: Arrays & Hashing (HashMap - Complement Lookup)
 *
 * Plain-English Logic:
 * 1. Create an empty HashMap ("seenMap") to store each number as the Key and its index as the Value.
 * 2. Loop through the array with index i: calculate partner = target - nums[i].
 * 3. Check if seenMap already contains that partner:
 *    - If yes, we found the pair -> return new int[] { seenMap.get(partner), i }.
 *    - If no, save the current number and its index into seenMap: seenMap.put(nums[i], i).
 * 4. If no pair is found after scanning the array, return an empty array (new int[] {}).
 *
 * Time Complexity: O(n) - We scan the array once, and HashMap lookup/insert takes O(1) average time.
 * Space Complexity: O(n) - In the worst case, we store up to n - 1 numbers in the HashMap.
 */

package array_and_hashing;

import java.util.HashMap;
import java.util.Arrays;
import java.util.Map;

public class TwoSum {
    public static int[] twoSum(int[]nums, int target){
        Map<Integer, Integer> seenMap = new HashMap<>();
        for(int i =0; i<nums.length; i++){
            int current = nums[i];
            int partner = target - current;
            if(seenMap.containsKey(partner)){
                return new int[] {seenMap.get(partner), i};
            }
            seenMap.put(current, i);
        }
        return new int[]{};
    }

    public static void main(String[] args) {
        int[] num1 = {2,7,11,15};
        System.out.println("Test 1 (expected [0,1]): " + Arrays.toString(twoSum(num1, 9)));

        int[] num2 = {3,2,4};
        System.out.println("Test 2 (expected [1,2]): " + Arrays.toString(twoSum(num2, 6)));
    }
}
