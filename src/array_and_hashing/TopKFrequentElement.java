package array_and_hashing;
/*
 * Problem: Top K Frequent Elements (LeetCode #347)
 * Pattern: Arrays & Hashing (HashMap Counting + Bucket Sort)
 *
 * Plain-English Logic:
 * 1. Use a HashMap to count how many times each number appears (Number -> Count).
 * 2. Create an array of "Count Boxes" (lists) from 0 up to nums.length.
 *    Drop each number into the box matching its count.
 * 3. Walk backwards from the highest box down to Box #1, collecting numbers
 *    until we have k winners, then return them.
 *
 * Time Complexity: O(n) - We walk through the numbers and boxes in single passes (no slow sorting).
 * Space Complexity: O(n) - For the HashMap and the count boxes.
 */

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class TopKFrequentElement {
    public static int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> count = new HashMap<>();
        for (int num : nums) {
            count.put(num, count.getOrDefault(num, 0) + 1);
        }
        List<Integer>[] boxes = new List[nums.length + 1];
        for (int i = 0; i < boxes.length; i++) {
            boxes[i] = new ArrayList<>();
        }
        for (int num : count.keySet()) {
            int freq = count.get(num);
            boxes[freq].add(num);
        }
        int[] result = new int[k];
        int index = 0;

        for (int boxNum = boxes.length - 1; boxNum >= 1 && index < k; boxNum--) {
            for (int num : boxes[boxNum]) {
                result[index] = num;
                index++;
                if (index == k) {
                    return result;
                }
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int[] nums = {4, 4, 7, 7, 7, 9};
        int k = 2;
        System.out.println("Top " + k + " Frequent: " + Arrays.toString(topKFrequent(nums, k)));
    }
}
