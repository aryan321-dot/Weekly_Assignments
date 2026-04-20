import java.util.Scanner;
public class l3q2 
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

    public static char[] findUniqueCharacters(String str) 
    {
        int len = getLength(str);
        char[] temp = new char[len];
        int uniqueCount = 0;
        for (int i = 0; i < len; i++) 
        {
            char currentChar = str.charAt(i);
            boolean isUnique = true;
            for (int j = 0; j < i; j++) 
            {
                if (str.charAt(j) == currentChar) 
                {
                    isUnique = false;
                    break;
                }
            }
            if (isUnique) 
            {
                temp[uniqueCount++] = currentChar;
            }
        }
        char[] result = new char[uniqueCount];
        for (int i = 0; i < uniqueCount; i++) 
        {
            result[i] = temp[i];
        }
        return result;
    }

    public static void main(String[] args) 
    {
        try(Scanner scanner = new Scanner(System.in))
        {
            System.out.print("Enter a string: ");
            String input = scanner.nextLine();
            char[] uniqueChars = findUniqueCharacters(input);
            System.out.print("Unique characters: ");
            for (char c : uniqueChars) 
            {
                System.out.print(c + " ");
            }
        }
    }
}