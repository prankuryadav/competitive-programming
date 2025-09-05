import java.util.Scanner;

public class readprint1darraydemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i, n = 0, min = 0, max = 0;
        int a[] = new int[100];
        System.out.println("enter number of elements:");
        n = sc.nextInt();
        System.out.println("enter array elements:");
        for (i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        System.out.println("array elements are:");
        for (i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
            a[i] = sc.nextInt();
            System.out.print("\n array is :");
            for (i = 0; i < n; i++) {
                System.out.print(a[i] + " ");
            }
            min = a[0];
            max = a[0];
            for (i = 1; i < n; i++) {
                if (a[i] < min) {
                    min = a[i];
                }
                if (a[i] > max) {
                    max = a[i];
                }
                System.out.println("\n minimum element is:" + min);
                System.out.println("\n maximum element is:" + max);
            }

        }
        sc.close();
    }
}
