import java.util.Scanner;
public class l2q1 
{
    public static int[] getFactors(int n) 
    {
        int count = 0;
        for (int i = 1; i <= n; i++)
            if (n % i == 0) 
                count++;

        int[] factors = new int[count];
        int index = 0;
        for (int i = 1; i <= n; i++) 
        {
            if (n % i == 0)
                factors[index++] = i;
        }
        return factors;
    }

    public static int getSum(int[] factors) 
    {
        int sum = 0;
        for (int f : factors) sum += f;
        return sum;
    }

    public static long getProduct(int[] factors) 
    {
        long product = 1;
        for (int f : factors) product *= f;
        return product;
    }

    public static double getSumOfSquares(int[] factors)
    {
        double sumSq = 0;
        for (int f : factors) 
        {
            sumSq += Math.pow(f, 2);
        }
        return sumSq;
    }

    public static void main(String[] args) 
    {
        try(Scanner scanner = new Scanner(System.in))
        {
            System.out.print("Enter a number: ");
            int num = scanner.nextInt();
            int[] factors = getFactors(num);
            System.out.print("Factors: ");
            for (int f : factors) 
                System.out.print(f + " ");
        
            System.out.println("\nSum of factors: " + getSum(factors));
            System.out.println("Product of factors: " + getProduct(factors));
            System.out.println("Sum of squares of factors: " + getSumOfSquares(factors));
        }
    }
}