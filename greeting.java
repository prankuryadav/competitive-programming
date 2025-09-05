import java.util.Scanner;

public class greeting
 {
    public static void main (String args [])
    {
        Scanner sc=new Scanner (System.in);
        int hrs;
        System.out.println("enter the hours");
        hrs=sc.nextInt();
        if(hrs<12)
        {
            System.out.println("Good Morning");
        }
        else if(hrs<17)
        {
            System.out.println("Good Afternoon");
        }
        else if(hrs<24)
        {
            System.out.println("Good Evening");
        }
    }
 }        