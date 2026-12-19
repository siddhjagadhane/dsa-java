package array_and_hashing;

/*
 * Problem: Valid Sudoku (LeetCode #36)
 * Pattern: Arrays & Hashing (3 HashSet Arrays for Rows, Columns, and 3x3 Boxes)
 *
 * Plain-English Logic:
 * 1. Create 3 arrays of 9 HashSets: rows[9], cols[9], and boxes[9].
 * 2. Loop through every cell (r, c) on the 9x9 board:
 *    - If board[r][c] == '.', skip it.
 *    - Calculate boxIndex = (r / 3) * 3 + (c / 3) to map (r, c) to box 0..8.
 *    - Try adding the digit into rows[r], cols[c], and boxes[boxIndex].
 *    - If any .add() returns false, we found a duplicate -> return false immediately.
 * 3. If both loops finish with zero duplicates, return true.
 *
 * Time Complexity: O(1) - Fixed 9x9 board (at most 81 cells checked once).
 * Space Complexity: O(1) - Fixed 27 HashSets holding at most 9 digits each.
 */

import java.util.HashSet;
import java.util.Set;

public class ValidSudoku {
    public static boolean isValidSudoku(char[][] board) {
        Set<Character>[] rows = new HashSet[9];
        Set<Character>[] cols = new HashSet[9];
        Set<Character>[] boxes = new HashSet[9];

        for (int i = 0; i < 9; i++) {
            rows[i] = new HashSet<>();
            cols[i] = new HashSet<>();
            boxes[i] = new HashSet<>();
        }
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                char val = board[r][c];
                if (val == '.') {
                    continue;
                }
                int boxIndex = (r / 3) * 3 + (c / 3);
                if (!rows[r].add(val) || !cols[c].add(val) || !boxes[boxIndex].add(val)) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {
        char[][] board = {
                {'5', '3', '.', '.', '7', '.', '.', '.', '.'},
                {'6', '.', '.', '1', '9', '5', '.', '.', '.'},
                {'.', '9', '8', '.', '.', '.', '.', '6', '.'},
                {'8', '.', '.', '.', '6', '.', '.', '.', '3'},
                {'4', '.', '.', '8', '.', '3', '.', '.', '1'},
                {'7', '.', '.', '.', '2', '.', '.', '.', '6'},
                {'.', '6', '.', '.', '.', '.', '2', '8', '.'},
                {'.', '.', '.', '4', '1', '9', '.', '.', '5'},
                {'.', '.', '.', '.', '8', '.', '.', '7', '9'}
        };
        System.out.println("Is Valid Sudoku? " + isValidSudoku(board));
    }
}
