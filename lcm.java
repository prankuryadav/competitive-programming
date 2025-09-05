import java.util.Scanner;

class lcm {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a, b, lcm = 0, i, r1, r2;
        System.out.print("\n enter a&b:");
        a = sc.nextInt();
        b = sc.nextInt();
        for (i = b; i <= a * b; i++) {
            r1 = i % a;
            r2 = i % b;
            if (r1 == 0 && r2 == 0) {
                lcm = i;
                break;
            }
        }
        System.out.println("lcm=" + lcm);

    }
}