import java.util.Scanner;
public class l3q4 
{
    public static int getDigitCount(int n) 
    {
        if (n == 0) return 1;
        int count = 0;
        int temp = Math.abs(n);
        while (temp > 0) 
        {
            count++;
            temp /= 10;
        }
        return count;
    }

    public static int[] getDigitsArray(int n) 
    {
        int count = getDigitCount(n);
        int[] digits = new int[count];
        int temp = Math.abs(n);
        for (int i = count - 1; i >= 0; i--) 
        {
            digits[i] = temp % 10;
            temp /= 10;
        }
        return digits;
    }

    public static int[] reverseArray(int[] arr) 
    {
        int[] reversed = new int[arr.length];
        for (int i = 0; i < arr.length; i++) 
        {
            reversed[i] = arr[arr.length - 1 - i];
        }
        return reversed;
    }

    public static boolean areArraysEqual(int[] arr1, int[] arr2) 
    {
        if (arr1.length != arr2.length) return false;
        for (int i = 0; i < arr1.length; i++) 
        {
            if (arr1[i] != arr2[i]) return false;
        }
        return true;
    }

    public static boolean isPalindrome(int n) 
    {
        int[] original = getDigitsArray(n);
        int[] reversed = reverseArray(original);
        return areArraysEqual(original, reversed);
    }

    public static boolean isDuckNumber(int n) 
    {
        int[] digits = getDigitsArray(n);
        for (int digit : digits) 
        {
            if (digit != 0) return true;
        }
        return false;
    }

    public static void main(String[] args) 
    {
        try(Scanner scanner = new Scanner(System.in))
        {
            System.out.print("Enter a number: ");
            int num = scanner.nextInt();

            int[] digits = getDigitsArray(num);
            System.out.println("Digit count: " + getDigitCount(num));
            System.out.println("Is palindrome: " + isPalindrome(num));
            System.out.println("Is duck number: " + isDuckNumber(num));
        }
    }
}