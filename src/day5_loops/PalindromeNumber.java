package day5_loops;

public class PalindromeNumber {

	public static void main(String[] args) {

		int num = 113311;         // Input number
		int originalNum = num; // Store original number
		int reverse = 0;

		while (num > 0) {
			int digit = num % 10;       // Get last digit
			reverse = reverse * 10 + digit; // Build reverse number
			num = num / 10;             // Remove last digit
		}

		// Check if original and reverse are the same
		if (originalNum == reverse) {
			System.out.println(originalNum + " is a Palindrome number.");
		} else {
			System.out.println(originalNum + " is not a Palindrome number.");
		}

	}

}
