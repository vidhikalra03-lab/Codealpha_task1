import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {

    static class Student {
        String name;
        double score;

        Student(String name, double score) {
            this.name = name;
            this.score = score;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.println("=== CodeAlpha: Student Grade Tracker ===");
        int count = 0;

        while (true) {
            System.out.print("Enter number of students: ");
            if (scanner.hasNextInt()) {
                count = scanner.nextInt();
                scanner.nextLine(); // clear newline
                if (count > 0) break;
            } else {
                scanner.nextLine();
            }
            System.out.println("Please enter a valid positive number.");
        }

        for (int i = 0; i < count; i++) {
            System.out.println("\nStudent " + (i + 1) + ":");
            System.out.print("Name: ");
            String name = scanner.nextLine().trim();
            while (name.isEmpty()) {
                System.out.print("Name cannot be empty. Enter Name: ");
                name = scanner.nextLine().trim();
            }

            double score = -1;
            while (true) {
                System.out.print("Score (0 - 100): ");
                if (scanner.hasNextDouble()) {
                    score = scanner.nextDouble();
                    scanner.nextLine(); // clear newline
                    if (score >= 0 && score <= 100) break;
                } else {
                    scanner.nextLine();
                }
                System.out.println("Invalid score! Enter a value between 0 and 100.");
            }

            students.add(new Student(name, score));
        }

        double total = 0;
        Student highest = students.get(0);
        Student lowest = students.get(0);

        for (Student s : students) {
            total += s.score;
            if (s.score > highest.score) highest = s;
            if (s.score < lowest.score) lowest = s;
        }

        double average = total / students.size();

        System.out.println("\n================ SUMMARY REPORT ================");
        System.out.printf("%-5s %-20s %-10s %-10s%n", "No.", "Student Name", "Score", "Grade");
        System.out.println("------------------------------------------------");

        for (int i = 0; i < students.size(); i++) {
            Student s = students.get(i);
            String grade = getLetterGrade(s.score);
            System.out.printf("%-5d %-20s %-10.2f %-10s%n", (i + 1), s.name, s.score, grade);
        }

        System.out.println("------------------------------------------------");
        System.out.printf("Total Students : %d%n", students.size());
        System.out.printf("Average Score  : %.2f%n", average);
        System.out.printf("Highest Score  : %.2f (%s)%n", highest.score, highest.name);
        System.out.printf("Lowest Score   : %.2f (%s)%n", lowest.score, lowest.name);
        System.out.println("================================================");

        scanner.close();
    }

    private static String getLetterGrade(double score) {
        if (score >= 90) return "A+";
        if (score >= 80) return "A";
        if (score >= 70) return "B";
        if (score >= 60) return "C";
        if (score >= 50) return "D";
        return "F";
    }
}
