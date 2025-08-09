import java.util.Scanner;

public class CgpaCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of subjects: ");
        int n = sc.nextInt();

        double totalGradePoints = 0;
        int totalCredits = 0;

        for (int i = 1; i <= n; i++) {
            System.out.print("Enter credits for subject " + i + ": ");
            int credits = sc.nextInt();

            System.out.print("Enter grade point for subject " + i + " (0-10): ");
            double gradePoint = sc.nextDouble();

            totalGradePoints += credits * gradePoint;
            totalCredits += credits;
        }

        double cgpa = totalGradePoints / totalCredits;

        System.out.printf("Your CGPA is: %.2f\n", cgpa);

        sc.close();
    }
}
