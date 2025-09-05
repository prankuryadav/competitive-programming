import java.util.Scanner;

class shift{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a, b, i, r1, r2;
        System.out.print("\n enter a&b:");
        a = sc.nextInt();
        b = sc.nextInt();
        r1 = a << 2;
        r2 = b >> 2;
        System.out.println("left shift of a=" + r1);
        System.out.println("right shift of b=" + r2);

    }
}