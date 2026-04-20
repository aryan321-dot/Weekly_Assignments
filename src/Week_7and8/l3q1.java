import java.util.Random;
public class l3q1
{
    public static int getSum(int[] heights) 
    {
        int sum = 0;
        for (int h : heights) sum += h;
        return sum;
    }

    public static double getMean(int[] heights) 
    {
        return (double) getSum(heights) / heights.length;
    }

    public static int getShortest(int[] heights) 
    {
        int shortest = heights[0];
        for (int i = 1; i < heights.length; i++) 
        {
            if (heights[i] < shortest) 
                shortest = heights[i];
        }
        return shortest;
    }

    public static int getTallest(int[] heights) 
    {
        int tallest = heights[0];
        for (int i = 1; i < heights.length; i++) 
        {
            if (heights[i] > tallest) 
                tallest = heights[i];
        }
        return tallest;
    }

    public static void main(String[] args) 
    {
        int[] heights = new int[11];
        Random random = new Random();
        for (int i = 0; i < heights.length; i++) 
        {
            heights[i] = random.nextInt(101) + 150; 
        }
        System.out.print("Player heights: ");
        for (int h : heights) System.out.print(h + " ");
        System.out.println();

        System.out.println("Shortest height: " + getShortest(heights) + " cm");
        System.out.println("Tallest height: " + getTallest(heights) + " cm");
        System.out.println("Mean height: " + String.format("%.2f", getMean(heights)) + " cm");
    }
}