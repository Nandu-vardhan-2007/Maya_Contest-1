// King Tours
// Program Description
// King loves going on tours with his friends.
// He has:

// N cars that can seat 5 people each

// M cars that can seat 7 people each

// You need to find the maximum number of people that can travel together in these cars.

// Input Format
// A single line containing two space-separated integers:

// N — number of 5-seater cars

// M — number of 7-seater cars

// Output Format
// Print a single integer — the maximum number of people who can travel together.

// Constraints
// mathematica
// Copy
// Edit
// 0 ≤ N, M ≤ 100
// Explanation
// The formula is simple:

// mathematica
// Copy
// Edit
// Total People = (N × 5) + (M × 7)
// Where:

// N × 5 is total capacity of all 5-seater cars

// M × 7 is total capacity of all 7-seater cars

// Example-1
// Input

// Copy
// Edit
// 4 8
// Calculation

// makefile
// Copy
// Edit
// 4 × 5 = 20
// 8 × 7 = 56
// Total = 20 + 56 = 76
// Output

// Copy
// Edit
// 76
// Example-2
// Input

// Copy
// Edit
// 2 13
// Calculation

// makefile
// Copy
// Edit
// 2 × 5 = 10
// 13 × 7 = 91
// Total = 101
// Output

// Copy
// Edit
// 101
// Example-3
// Input

// Copy
// Edit
// 14 5
// Calculation

// makefile
// Copy
// Edit
// 14 × 5 = 70
// 5 × 7 = 35
// Total = 105
// Output

// Copy
// Edit
// 105
import java.util.*;

public class KingTours {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int N = sc.nextInt(); // Number of 5-seater cars
            int M = sc.nextInt(); // Number of 7-seater cars
            
            int totalPeople = (N * 5) + (M * 7);
            
            System.out.println(totalPeople);
        }
    }
}
