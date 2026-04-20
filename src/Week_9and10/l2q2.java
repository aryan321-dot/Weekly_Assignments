import java.util.Arrays;
import java.util.Scanner;
public class l2q2 
{
    public static int getLength(String str) 
    {
        int count = 0;
        try 
        {
            while (true) 
            {
                str.charAt(count);
                count++;
            }
        } 
        catch (StringIndexOutOfBoundsException e) 
        {
            return count;
        }
    }

    public static String[] splitString(String str) 
    {
        int len = getLength(str);
        if (len == 0) return new String[0];

        int wordCount = 1;
        for (int i = 0; i < len; i++) 
        {
            if (str.charAt(i) == ' ') wordCount++;
        }

        String[] words = new String[wordCount];
        int wordIndex = 0;
        int start = 0;

        for (int i = 0; i <= len; i++) 
        {
            if (i == len || str.charAt(i) == ' ') 
            {
                words[wordIndex++] = str.substring(start, i);
                start = i + 1;
            }
        }
        return words;
    }

    public static boolean compareArrays(String[] arr1, String[] arr2) 
    {
        return Arrays.equals(arr1, arr2);
    }

    public static void main(String[] args) 
    {
        try(Scanner scanner = new Scanner(System.in))
        {
            System.out.print("Enter a sentence: ");
            String input = scanner.nextLine();

            String[] manualSplit = splitString(input);
            String[] builtInSplit = input.split(" ");

            boolean result = compareArrays(manualSplit, builtInSplit);
            System.out.println("Manual split: " + Arrays.toString(manualSplit));
            System.out.println("Built-in split: " + Arrays.toString(builtInSplit));
            System.out.println("Results match: " + result);
        }
    }
}