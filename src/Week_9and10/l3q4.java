import java.util.Scanner;
public class l3q4 
{
    public static String[][] getFrequency(String str) 
    {
        int[] freq = new int[256];
        for (int i = 0; i < str.length(); i++) 
        {
            char c = str.charAt(i);
            freq[c]++;
        }
        int uniqueCount = 0;
        for (int i = 0; i < 256; i++) 
        {
            if (freq[i] > 0) 
                uniqueCount++;
        }
        String[][] result = new String[uniqueCount][2];
        int index = 0;
        for (int i = 0; i < 256; i++) 
        {
            if (freq[i] > 0) 
            {
                result[index][0] = String.valueOf((char) i);
                result[index][1] = String.valueOf(freq[i]);
                index++;
            }
        }
        return result;
    }

    public static void main(String[] args) 
    {
        try(Scanner scanner = new Scanner(System.in))
        {
            System.out.print("Enter a string: ");
            String input = scanner.nextLine();

            String[][] frequencyData = getFrequency(input);
  
            System.out.println("Character | Frequency");
            System.out.println("---------------------");
            for (int i = 0; i < frequencyData.length; i++) 
            {
                System.out.println(frequencyData[i][0] + "         | " + frequencyData[i][1]);
            }
        }
    }
}