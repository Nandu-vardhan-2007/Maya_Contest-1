// Almost Lucky
// Program Description
// Thomas loves lucky numbers.
// A lucky number is a positive integer whose decimal representation contains only the digits 4 and 7.

// Examples:
// ✅ 4, 7, 47, 7744 (only contains 4 & 7)
// ❌ 5, 17, 467 (contains other digits)

// Thomas defines an Almost Lucky number as:

// A number where the count of lucky digits (4 or 7) is itself a lucky number.

// You need to check for each given number N whether it is Almost Lucky.

// Input Format
// First line: Integer T — number of test cases

// Next T lines: Each contains a single integer N

// Output Format
// For each integer N, print:

// objectivec
// Copy
// Edit
// YES   // if N is Almost Lucky
// NO    // otherwise
// Constraints
// r
// Copy
// Edit
// 1 ≤ T ≤ 100
// 1 ≤ N ≤ 10^18
// Example-1
// Input

// Copy
// Edit
// 2
// 4444013
// 40047
// Output

// objectivec
// Copy
// Edit
// YES
// NO
// Explanation:

// 4444013 → Lucky digits = 4,4,4,4 → count = 4 → 4 is lucky ✅ → YES

// 40047 → Lucky digits = 4,4,7 → count = 3 → 3 is not lucky ❌ → NO

//CODE:

import java.util.*;

public class AlmostLucky {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int T = sc.nextInt();

            while (T-- > 0) {
                String N = sc.next(); // Read as string to handle up to 10^18
                int luckyCount = 0;

                // Count lucky digits
                for (char ch : N.toCharArray()) {
                    if (ch == '4' || ch == '7') {
                        luckyCount++;
                    }
                }

                // Check if luckyCount is a lucky number
                if (isLucky(luckyCount)) {
                    System.out.println("YES");
                } else {
                    System.out.println("NO");
                }
            }
        }
    }

    // Function to check if a number is lucky
    private static boolean isLucky(int num) {
        if (num == 0) return false;
        while (num > 0) {
            int digit = num % 10;
            if (digit != 4 && digit != 7) {
                return false;
            }
            num /= 10;
        }
        return true;
    }
}
