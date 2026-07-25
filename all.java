import java.util.*;

public class Main
{
    static boolean isprime(int n)
    {
        for(int i = 2; i <= n / 2; i++)
        {
            if(n % i == 0)
            {
                return false;
            }
        }
        return true;
    }

    public static void Main(String[] args)
    {
        Scanner scan = new Scanner(System.in);

        int n = scan.nextInt();

        System.out.println(isprime(n));
    }
}