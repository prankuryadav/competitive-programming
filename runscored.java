import java.util.Scanner;
public class runscored {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       int balls[] = new int[6];
       int i, total=0,dotballs=0,highestruns=0;
         System.out.println("enter runs scored in 6 balls:");
            for(i=0;i<6;i++)  
            {
                balls[i]=sc.nextInt();
                total=total+balls[i];
                if(balls[i]==0)
                {
                    dotballs++;
                }
                if(balls[i]>highestruns)
                {
                    highestruns=balls[i];
                }
            }
            System.out.println("runs scored in 6 balls are:");
            for(i=0;i<6;i++)
            {
                System.out.print(balls[i]+" ");
            }
            System.out.println("\n total runs scored in 6 balls are:"+total);
            System.out.println("\n number of dot balls are:"+dotballs);
            System.out.println("\n highest runs scored in a ball is:"+highestruns);
            sc.close();
    }
}