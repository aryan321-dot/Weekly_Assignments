import java.util.*;
class l1q10 
{
    public static String convertToLowercase(String str) 
    {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < str.length(); i++) 
        {
            char c = str.charAt(i);
            if (c >= 'A' && c <= 'Z') 
                result.append((char) (c + 32)); 
            else
                result.append(c);
        }
        return result.toString();
    }

    public static boolean compareStrings(String s1, String s2) 
    {
        if (s1.length() != s2.length()) 
            return false;
        for (int i = 0; i < s1.length(); i++) 
        {
            if (s1.charAt(i) != s2.charAt(i))
                return false;
        }
        return true;
    }

    public static void main(String[] args) 
    {
        try(Scanner scanner = new Scanner(System.in))
        {
            System.out.print("Enter a text string: ");
            String input = scanner.nextLine();

            String manualLower = convertToLowercase(input);
            String builtInLower = input.toLowerCase();

            boolean result = compareStrings(manualLower, builtInLower);

            System.out.println("Manual conversion: " + manualLower);
            System.out.println("Built-in conversion: " + builtInLower);
            System.out.println("Do the results match? " + result);
        }
    }
}