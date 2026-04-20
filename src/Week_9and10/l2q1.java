import java.util.Scanner;
class l2q1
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

    public static void main(String[] args) 
    {
        try(Scanner scanner = new Scanner(System.in))
        {
            System.out.print("Enter a string: ");
            String input = scanner.next();
            int manualLength = getLength(input);
            int builtInLength = input.length();
            System.out.println("Length using user-defined method: " + manualLength);
            System.out.println("Length using built-in method: " + builtInLength);
        }
    }
}