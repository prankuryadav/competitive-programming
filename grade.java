import java.util.Scanner;
public class grade
{
    public static void main(String[] args)
    {
        int r1,r2,r3;
        int marks;
        char grade;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter marks for three subjects: ");
        r1 = sc.nextInt();
        r2 = sc.nextInt();
        r3 = sc.nextInt();
        marks = (r1 + r2 + r3) / 3; 
        if (marks >= 90) {
            grade = 'A';
        } else if (marks >= 80) {
            grade = 'B';
        } else if (marks >= 70) {
            grade = 'C';
        } else if (marks >= 60) {
            grade = 'D';
        } else if (marks >= 60) {
            grade = 'D';
        } else {

            grade = 'E';

        
        }
        System.out.println("Grade: " + grade);
    } 
    
}
