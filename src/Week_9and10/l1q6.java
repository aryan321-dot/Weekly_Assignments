import java.util.*;
class l1q6
{
    public static void generateException(String str) 
    {
        System.out.println("Generating exception: start index > end index...");
        str.substring(5, 2);
    }

    public static void handleException(String str) 
    {
        try 
        {
            System.out.println("Handling exception: start index > end index...");
            str.substring(5, 2);
        } 
        catch (IllegalArgumentException e) 
        {
            System.out.println("Caught IllegalArgumentException: " + e.getMessage());
        } 
        catch (RuntimeException e) 
        {
            System.out.println("Caught generic RuntimeException: " + e.getMessage());
        }
    }

    public static void main(String[] args)
     {
        try(Scanner scanner = new Scanner(System.in))
        {
            System.out.print("Enter a string (at least 6 characters): ");
            String input = scanner.next();
            generateException(input);  
            handleException(input); 
        }
    }
}