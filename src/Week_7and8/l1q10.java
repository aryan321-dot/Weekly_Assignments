import java.util.Scanner;
public class l1q10 
{
    public static double calculateWindChill(double temperature, double windSpeed) 
    {
        // Formula: 35.74 + 0.6215 * T + (0.4275 * T - 35.75) * V^0.16
        double windChill = 35.74 + (0.6215 * temperature) + ((0.4275 * temperature - 35.75) * Math.pow(windSpeed, 0.16));
        return windChill;
    }

    public static void main(String[] args) 
    {
        try(Scanner scanner = new Scanner(System.in))
        {
            System.out.print("Enter temperature in Fahrenheit: ");
            double temp = scanner.nextDouble();
            System.out.print("Enter wind speed in miles per hour: ");
            double windSpeed = scanner.nextDouble();

            if (temp > 50 || windSpeed < 3) 
                System.out.println("Note: Wind chill formula is typically valid for temperatures <= 50°F and wind speeds >= 3 mph.");

            double result = calculateWindChill(temp, windSpeed);
            System.out.printf("The calculated Wind Chill is: %.2f°F%n", result);
        }
    }
}