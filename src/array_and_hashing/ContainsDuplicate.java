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
