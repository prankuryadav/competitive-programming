import java.util.Scanner;

public class gcd
 {
    public static void main (String args [])
    {
        Scanner sc=new Scanner (System.in);
        int a,b,gcd=0,i,r1,r2;
        System.out.print("\n enter a&b:");
        a=sc.nextInt();
        b=sc.nextInt();
        for(i=a;i>=1;i--)
        {
            r1=a%i;
            r2=b%i;
            if(r1==0 &&  r2==0)
            {
                gcd=i;
                break;
            }
        }
        System.out.println("Gcd = " + gcd );
        sc.close();
    }
}