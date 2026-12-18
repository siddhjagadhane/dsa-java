package array_and_hashing;
/*
 * Problem: Product of Array Except Self (LeetCode #238)
 * Pattern: Arrays & Hashing (Prefix & Suffix Products)
 *
 * Plain-English Logic:
 * 1. Create a result array of the same length as nums.
 * 2. Walk Left -> Right with leftProduct = 1:
 *    - Save leftProduct into result[i] (everything strictly to the left).
 *    - Multiply leftProduct by nums[i] for the next spot.
 * 3. Walk Right -> Left with rightProduct = 1:
 *    - Multiply result[i] by rightProduct (now left * right).
 *    - Multiply rightProduct by nums[i] for the next spot to the left.
 * 4. Return result.
 *
 * Time Complexity: O(n) - Two simple loops through the array.
 * Space Complexity: O(1) - Extra space (not counting the output array we must return).
 */

import java.util.Arrays;

public class ProductExceptSelf {
    public static int[] productExceptSelf(int[] num) {
        int n = num.length;
        int[] result = new int[n];

        int leftProduct = 1;
        for (int i = 0; i < n; i++) {
            result[i] = leftProduct;
            leftProduct = leftProduct * num[i];
        }
        int rightProduct = 1;
        for (int i = n - 1; i >= 0; i--) {
            result[i] = result[i] * rightProduct;
            rightProduct = rightProduct * num[i];
        }
        return result;
    }

    public static void main(String[] args) {
        int[] num = {1, 2, 3, 4};
        System.out.println("Output: " + Arrays.toString(productExceptSelf(num)));
    }
}
