// Count numbers between even and odd numbers or vice versa
// Program Description
// Find out the count of numbers which are in-between even and odd elements or vice versa in the array.

// Input Format
// First line contains an integer N which indicates the length of the array.

// Next line contains N array elements.

// Output Format
// Display the count.

// Constraints
// mathematica

// 1 ≤ N ≤ 100
// Example
// Input-1


// 5
// 1 3 2 5 4
// Output-1


// 1
// Explanation
// We need to find numbers that have different parity neighbors.
// Here:

// Number 2 has neighbors 3 (odd) and 5 (odd) → not valid

// Number 3 has neighbors 1 (odd) and 2 (even) → valid ✅
// So only 1 number satisfies the condition.

//CODE: 

import java.util.*;

public class EvenOddBetween {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();
            int[] arr = new int[n];

            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            int count = 0;

            // Check numbers between two neighbors
            for (int i = 1; i < n - 1; i++) {
                if ((arr[i - 1] % 2 == 0 && arr[i + 1] % 2 != 0) ||
                    (arr[i - 1] % 2 != 0 && arr[i + 1] % 2 == 0)) {
                    count++;
                }
            }

            System.out.println(count);
        }
    }
}
