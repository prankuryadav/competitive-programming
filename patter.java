import java.util.Scanner;
public class patter{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i, j, n ;
        System.out.println("enter number"); 
        n=sc.nextInt();
        int stars=1; int spaces=n-1;
        for(i=1; i<=n; i++) {
            for(j=1; j<=spaces; j++) {
                System.out.print("1 ");
            }
            for(j=1; j<=stars; j++) {
                System.out.print("j");
            }
            System.out.println();
            stars ++;
            spaces--;

        }
    }
}
