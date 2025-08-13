// Confusing Sum
// Program Description
// You're given a string S of length N. You need to find the absolute difference between SumX and SumY.

// SumX = sum of ASCII values of uppercase vowels and ASCII values of lowercase consonants.

// SumY = sum of ASCII values of lowercase vowels and ASCII values of uppercase consonants.

// Finally, print:

// scss
// Copy
// Edit
// abs(SumX - SumY)
// Input Format
// First line: Integer N (length of the string).

// Second line: String S.

// Output Format
// Print the absolute difference between SumX and SumY.

// Constraints
// css
// Copy
// Edit
// 1 ≤ N ≤ 100
// S contains only alphabets (a-z, A-Z)
// Example
// Input-1

// Copy
// Edit
// 4
// AbaB
// Output-1

// Copy
// Edit
// 0
// Input-2

// Copy
// Edit
// 5
// AbaBZ
// Output-2

// Copy
// Edit
// 2
// Explanation of Example-1
// For "AbaB":

// Uppercase vowels: 'A' → 65 → goes to SumX.

// Lowercase consonants: 'b' → 98 → goes to SumX.

// Lowercase vowels: 'a' → 97 → goes to SumY.

// Uppercase consonants: 'B' → 66 → goes to SumY.

// SumX = 65 + 98 = 163
// SumY = 97 + 66 = 163
// abs(SumX - SumY) = 0
import java.util.*;

public class ConfusingSum {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String S = sc.next();

            int sumX = 0, sumY = 0;

            for (char ch : S.toCharArray()) {
                if (Character.isUpperCase(ch)) {
                    if ("AEIOU".indexOf(ch) != -1) {
                        sumX += ch; // Uppercase vowel → SumX
                    } else {
                        sumY += ch; // Uppercase consonant → SumY
                    }
                } else { // lowercase
                    if ("aeiou".indexOf(ch) != -1) {
                        sumY += ch; // Lowercase vowel → SumY
                    } else {
                        sumX += ch; // Lowercase consonant → SumX
                    }
                }
            }

            System.out.println(Math.abs(sumX - sumY));
        }
    }
}
