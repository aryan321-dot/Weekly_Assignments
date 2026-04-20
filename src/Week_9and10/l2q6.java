import java.util.Scanner;
public class l2q6
{
    public static String getCharType(char c) 
    {
        if (c >= 'A' && c <= 'Z') 
            c = (char) (c + 32);

        if (c < 'a' || c > 'z') 
            return "Not a Letter";
        else if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') 
            return "Vowel";
        else
            return "Consonant";
    }

    public static String[][] analyzeString(String str) 
    {
        int len = str.length();
        String[][] results = new String[len][2];

        for (int i = 0; i < len; i++) 
        {
            char c = str.charAt(i);
            results[i][0] = String.valueOf(c);
            results[i][1] = getCharType(c);
        }
        return results;
    }

    public static void displayTable(String[][] data) 
    {
        System.out.println("-------------------------");
        System.out.println("Character | Type");
        System.out.println("-------------------------");
        for (int i = 0; i < data.length; i++) 
        {
            System.out.printf("%-9s | %s%n", data[i][0], data[i][1]);
        }
        System.out.println("-------------------------");
    }

    public static void main(String[] args) 
    {
        try(Scanner scanner = new Scanner(System.in))
        {
            System.out.print("Enter a string: ");
            String input = scanner.nextLine();
            String[][] results = analyzeString(input);
            displayTable(results);
        }
    }
}