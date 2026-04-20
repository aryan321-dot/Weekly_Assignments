import java.util.*;
class l1q5 
{
    public static void generateException(String str) 
    {
        System.out.println("Attempting to access index out of bounds...");
        char c = str.charAt(str.length() + 1);
    }
    public static void handleException(String str) 
    {
        try 
        {
            System.out.println("Attempting to access index with try-catch...");
            char c = str.charAt(str.length() + 1);
        } 
        catch (StringIndexOutOfBoundsException e) 
        {
            System.out.println("Caught the exception: " + e);
        }
    }

    public static void main(String[] args)
    {
        try(Scanner scanner = new Scanner(System.in))
        {
            System.out.print("Enter a string: ");
            String input = scanner.next();
            generateException(input);
            handleException(input);
        }
    }
}