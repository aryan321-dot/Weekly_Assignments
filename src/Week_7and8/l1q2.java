import java.util.Scanner;
public class l1q2 
{
    public static int calculateHandshakes(int n) 
    {
        return (n * (n - 1)) / 2;
    }
    public static void main(String[] args) 
    {
        try(Scanner scanner = new Scanner(System.in))
        {
            System.out.print("Enter the number of students: ");
            int numberOfStudents = scanner.nextInt();
            int handshakes = calculateHandshakes(numberOfStudents);
            System.out.println("The maximum number of possible handshakes is: " + handshakes);
        }
    }
}