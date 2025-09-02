package String;

import java.util.Scanner;

public class CheckPalindrome {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string or number: ");
        String input = sc.nextLine();  // madam

        String reversed = ""; 

        for (int i = input.length() - 1; i >= 0; i--) {    //    m a d a m    (reverse order)
            reversed += input.charAt(i);  //       m a d a m          (in every reverse iteration added every character in reversed variable to reverse string string)
        }
        System.out.println(reversed);

        if (input.equals(reversed)) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not a palindrome");
        }
    }
}

// A palindrome means the entire string is the same forward and backward (not just first and last letter same)
// EX. 123, madam, 12321   and 12345 is this not palindrome
