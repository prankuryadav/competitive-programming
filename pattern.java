import java.util.Scanner;
public class pattern{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i, j, n = 5;
        System.out.println("enter number"); 
        n=sc.nextInt();
        int stars=1; int spaces=n-1;
        for(i=1; i<=n; i++) {
            for(j=1; j<=spaces; j++) {
                System.out.print(" ");
            }
            for(j=1; j<=stars; j++) {
                System.out.print("*");
            }
            System.out.println();
            stars ++;
            spaces--;
        }

    }
}
