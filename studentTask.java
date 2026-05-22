package task;

import java.util.*;

class QuizScoreAnalyzer {

    // Method to calculate grade
    public static String getGrade(int score) {
        if (score >= 90) return "A";
        else if (score >= 80) return "B";
        else if (score >= 70) return "C";
        else if (score >= 60) return "D";
        else return "F";
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        //  Number of students
        int n;
        do {
            System.out.print("Enter number of students: ");
            n = sc.nextInt();
        } while (n <= 0);

        sc.nextLine(); // consume newline

        String[] names = new String[n];
        int[] scores = new int[n];

        //  Input with validation
        for (int i = 0; i < n; i++) {
            System.out.print("Enter name of student " + (i + 1) + ": ");
            names[i] = sc.nextLine();

            while (true) {
                System.out.print("Enter quiz score for " + names[i] + ": ");
                int score = sc.nextInt();

                if (score >= 0 && score <= 100) {
                    scores[i] = score;
                    break;
                } else {
                    System.out.println("Invalid score! Enter between 0 and 100.");
                }
            }
            sc.nextLine(); // consume newline
        }

        //  Display Scores
        System.out.println("\n=== QUIZ SCORES ===");
        for (int i = 0; i < n; i++) {
            System.out.printf("%-15s : %d\n", names[i], scores[i]);
        }

        //  Statistics
        int total = 0, max = scores[0], min = scores[0];

        for (int score : scores) {
            total += score;
            if (score > max) max = score;
            if (score < min) min = score;
        }

        double avg = (double) total / n;

        //  Median
        int[] sorted = scores.clone();
        Arrays.sort(sorted);

        double median;
        if (n % 2 == 1) {
            median = sorted[n / 2];
        } else {
            median = (sorted[n / 2 - 1] + sorted[n / 2]) / 2.0;
        }

        System.out.println("\n=== STATISTICS ===");
        System.out.printf("Average score: %.1f\n", avg);
        System.out.println("Highest score: " + max);
        System.out.println("Lowest score: " + min);
        System.out.println("Median score: " + median);

        //  Grade Distribution
        int A = 0, B = 0, C = 0, D = 0, F = 0;

        for (int score : scores) {
            if (score >= 90) A++;
            else if (score >= 80) B++;
            else if (score >= 70) C++;
            else if (score >= 60) D++;
            else F++;
        }

        System.out.println("\n=== GRADE DISTRIBUTION ===");

        System.out.printf("A (90-100): %d students (%.1f%%)\n", A, (A * 100.0 / n));
        System.out.printf("B (80-89): %d students (%.1f%%)\n", B, (B * 100.0 / n));
        System.out.printf("C (70-79): %d students (%.1f%%)\n", C, (C * 100.0 / n));
        System.out.printf("D (60-69): %d students (%.1f%%)\n", D, (D * 100.0 / n));
        System.out.printf("F (0-59): %d students (%.1f%%)\n", F, (F * 100.0 / n));

        //  Students Above Average
        System.out.println("\n=== STUDENTS ABOVE AVERAGE ===");
        for (int i = 0; i < n; i++) {
            if (scores[i] > avg) {
                System.out.println(names[i] + " : " + scores[i]);
            }
        }

        //  Top Performers
        Integer[] index = new Integer[n];
        for (int i = 0; i < n; i++) index[i] = i;

        Arrays.sort(index, (a, b) -> scores[b] - scores[a]);

        System.out.println("\n=== TOP PERFORMERS ===");
        int limit = Math.min(3, n);

        for (int i = 0; i < limit; i++) {
            System.out.println((i + 1) + ". " + names[index[i]] + " : " + scores[index[i]]);
        }

        sc.close();
    }
}