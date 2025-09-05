import java.util.Scanner;

public class max
 {
    public static void main (String args [])
    {
        Scanner sc=new Scanner (System.in);
        int a, b, c, max;
        System.out.print("\n enter a&b:");
        a=sc.nextInt();
        b=sc.nextInt();
        c=sc.nextInt();
        if(a>=b)
        {
            if(a>=c)
            {
                max = a;
            }
            else
            {
                max = c;
            }
        }
        else
        {
            if(b>=c)
            {
                max = b;
            }
            else
            {
                max = c;
            }
        }
        System.out.println("Max = " + max);
    }
 }        
