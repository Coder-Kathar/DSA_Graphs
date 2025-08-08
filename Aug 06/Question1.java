import java.util.*;
public class Question1
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        int j = sc.nextInt();
        int m = sc.nextInt();
        int p = sc.nextInt();

        int count1 = (m / k);
        // System.out.println(count1);
        int count2 = (p / j);
        // System.out.println(count2);
        System.out.println("No of Monkeys left in the tree : " + (n - (count1 + count2)));
        sc.close();
    }
}