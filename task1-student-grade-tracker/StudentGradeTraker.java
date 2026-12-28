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
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.print("Enter number of students: ");
        int n = Integer.parseInt(sc.nextLine().trim());

        for (int i = 0; i < n; i++) {
            System.out.print("Student " + (i + 1) + " name: ");
            String name = sc.nextLine().trim();
            System.out.print("Score (0-100): ");
            double score = Double.parseDouble(sc.nextLine().trim());
            students.add(new Student(name, score));
        }

        if (students.isEmpty()) {
            System.out.println("No students entered.");
            return;
        }

        double sum = 0, highest = students.get(0).score, lowest = students.get(0).score;
        String topStudent = students.get(0).name, lowStudent = students.get(0).name;

        for (Student s : students) {
            sum += s.score;
            if (s.score > highest) {
                highest = s.score;
                topStudent = s.name;
            }
            if (s.score < lowest) {
                lowest = s.score;
                lowStudent = s.name;
            }
        }

        System.out.println("\n--- Summary Report ---");
        for (Student s : students) {
            System.out.printf("%-15s : %.2f%n", s.name, s.score);
        }
        System.out.printf("Average Score : %.2f%n", sum / students.size());
        System.out.printf("Highest Score : %.2f (%s)%n", highest, topStudent);
        System.out.printf("Lowest Score  : %.2f (%s)%n", lowest, lowStudent);
    }
}
