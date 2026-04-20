import java.util.Scanner;
public class l1q1 
{
    public static double calculateInterest(double principal, double rate, double time) 
    {
        return (principal * rate * time) / 100;
    }
    public static void main(String[] args) 
    {
        try(Scanner scanner = new Scanner(System.in))
        {
            System.out.print("Enter Principal: ");
            double p = scanner.nextDouble();
            System.out.print("Enter Rate: ");
            double r = scanner.nextDouble();
            System.out.print("Enter Time: ");
            double t = scanner.nextDouble();
            double interest = calculateInterest(p, r, t);
            System.out.println("The Simple Interest is " + interest + " for Principal " + p + ", Rate of Interest " + r + " and Time " + t);
        }
    }
}