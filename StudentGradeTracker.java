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
        ArrayList<Student> students = new ArrayList<>();
        try (Scanner input = new Scanner(System.in)) {
            while (true) {
                System.out.println("\n1. Add student\n2. Show report\n3. Exit");
                System.out.print("Choose: ");
                String choice = input.nextLine().trim();
                if (choice.equals("1")) {
                    System.out.print("Student name: ");
                    String name = input.nextLine().trim();
                    if (name.isEmpty()) {
                        System.out.println("Name cannot be empty.");
                        continue;
                    }
                    System.out.print("Score (0-100): ");
                    try {
                        double score = Double.parseDouble(input.nextLine().trim());
                        if (!Double.isFinite(score) || score < 0 || score > 100) {
                            System.out.println("Enter a score between 0 and 100.");
                            continue;
                        }
                        students.add(new Student(name, score));
                        System.out.println("Student added.");
                    } catch (NumberFormatException e) {
                        System.out.println("Please enter a number.");
                    }
                } else if (choice.equals("2")) {
                    showReport(students);
                } else if (choice.equals("3")) {
                    System.out.println("Goodbye!");
                    break;
                } else {
                    System.out.println("Choose 1, 2, or 3.");
                }
            }
        }
    }

    static void showReport(ArrayList<Student> students) {
        if (students.isEmpty()) {
            System.out.println("No students added yet.");
            return;
        }
        double total = 0;
        double highest = students.get(0).score;
        double lowest = students.get(0).score;
        System.out.println("\nStudent Grade Report");
        for (Student student : students) {
            System.out.printf("%s: %.2f%n", student.name, student.score);
            total += student.score;
            highest = Math.max(highest, student.score);
            lowest = Math.min(lowest, student.score);
        }
        System.out.printf("Average: %.2f%nHighest: %.2f%nLowest: %.2f%n",
                total / students.size(), highest, lowest);
    }
}
