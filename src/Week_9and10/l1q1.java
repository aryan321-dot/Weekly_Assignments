import java.util.*;
class l1q1 
{
    public static boolean compareStringsUsingCharAt(String s1, String s2) 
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
            System.out.print("Enter first string: ");
            String str1 = scanner.next();
            System.out.print("Enter second string: ");
            String str2 = scanner.next();

            boolean charAtResult = compareStringsUsingCharAt(str1, str2);
            boolean equalsResult = str1.equals(str2);
 
            System.out.println("Result using charAt(): " + charAtResult);
            System.out.println("Result using equals(): " + equalsResult);

            if (charAtResult == equalsResult)
                System.out.println("Both methods returned the same result.");
            else 
                System.out.println("The methods returned different results.");
        }
    }
}