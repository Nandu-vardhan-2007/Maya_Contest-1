// Good Numbers in a Grid
// Program Description
// We are given an N × N grid of integers.
// We define a number at position grid[i][j] as Good if and only if:

// It has numbers at all 4 diagonal corners (top-left, top-right, bottom-left, bottom-right).
// → This means grid[i][j] cannot be in the first row, last row, first column, or last column.

// The number is strictly smaller than all four diagonal corner numbers.

// We need to find the sum of all Good numbers.

// Input Format
// First line: Integer N (size of the grid)

// Next N lines: Each contains N integers (grid values)

// Output Format
// Print the sum of all Good numbers.

// Constraints
// css
// Copy
// Edit
// 1 ≤ N ≤ 20
// -1000 ≤ grid[i][j] ≤ 1000
// Example-1
// Input

// Copy
// Edit
// 4
// 11 10 5 34
// 25 2 26 9
// 3 10 22 47
// 11 6 12 3
// Explanation:
// We check only inner cells (excluding edges).

// grid[1][1] = 2 → Diagonal corners: 11, 5, 3, 22 → 2 < all → ✅ Good

// grid[2][1] = 10 → Diagonal corners: 25, 26, 11, 12 → 10 < all → ✅ Good

// Sum = 2 + 10 = 12

// Output

// Copy
// Edit
// 12
// Example-2
// Input

// Copy
// Edit
// 3
// 4 5 6
// 1 2 3
// 7 8 9
// Only grid[1][1] = 2 is inside:

// Corners: 4, 6, 7, 9 → 2 < all → ✅ Good
// Sum = 2

// Output

// Copy
// Edit
// 2
// Example-3
// Input

// Copy
// Edit
// 3
// 1 2 3
// 4 5 6
// 7 8 9
// Only grid[1][1] = 5 is inside:

// Corners: 1, 3, 7, 9 → 5 > 1 ❌ Not good
// Sum = 0

// Output

// Copy
// Edit
// 0


import java.util.*;

public class GoodNumbersGrid {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int N = sc.nextInt();
            int[][] grid = new int[N][N];

            // Reading grid
            for (int i = 0; i < N; i++) {
                for (int j = 0; j < N; j++) {
                    grid[i][j] = sc.nextInt();
                }
            }

            int sum = 0;

            // Loop only inner cells (exclude first and last row/column)
            for (int i = 1; i < N - 1; i++) {
                for (int j = 1; j < N - 1; j++) {
                    int val = grid[i][j];
                    int topLeft = grid[i - 1][j - 1];
                    int topRight = grid[i - 1][j + 1];
                    int bottomLeft = grid[i + 1][j - 1];
                    int bottomRight = grid[i + 1][j + 1];

                    if (val < topLeft && val < topRight &&
                        val < bottomLeft && val < bottomRight) {
                        sum += val;
                    }
                }
            }

            System.out.println(sum);
        }
    }
}
