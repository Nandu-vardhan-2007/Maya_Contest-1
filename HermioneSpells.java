// Hermione and Spells
// Program Description
// Hermione has three spells. Their powers are A, B, and C respectively.
// Initially, Hermione has 0 hit points, and if she uses a spell with power P, her number of hit points increases by P.

// Before going to sleep, Hermione wants to use exactly two spells out of these three.
// Find the maximum number of hit points Hermione can have after using the spells.

// It is guaranteed that A, B, and C values are distinct.

// Input Format
// Single line input contains three separated integer values.

// Output Format
// Display the output according to the description.

// Constraints
// mathematica
// Copy
// Edit
// 1 <= A, B, C <= 10000
// Example
// Input-1

// Copy
// Edit
// 10 14 18
// Output-1

// Copy
// Edit
// 32
// Input-2

// Copy
// Edit
// 16 18 47
// Output-2

// Copy
// Edit
// 65

//CODE:

import java.util.*;

public class HermioneSpells {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            // Read spell powers
            int A = sc.nextInt();
            int B = sc.nextInt();
            int C = sc.nextInt();

            // Calculate possible sums
            int sum1 = A + B;
            int sum2 = A + C;
            int sum3 = B + C;

            // Find the maximum
            int maxSum = Math.max(sum1, Math.max(sum2, sum3));

            // Output result
            System.out.println(maxSum);
        }
    }
}
