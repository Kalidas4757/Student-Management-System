import java.util.ArrayList;
import java.util.Scanner;

class Student {
    private int id;
    private String name;
    private String grade;

    // Constructor
    public Student(int id, String name, String grade) {
        this.id = id;
        this.name = name;
        this.grade = grade;
    }

    // Getters
    public int getId() {
        return id;
    }

    // toString method for display
    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Grade: " + grade;
    }
}

public class Main {
    private ArrayList<Student> students = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public void addStudent() {
        System.out.print("Enter Student ID: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // consume newline
        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Student Grade: ");
        String grade = scanner.nextLine();

        students.add(new Student(id, name, grade));
        System.out.println("Student added successfully!\n");
    }

    public void removeStudent() {
        System.out.print("Enter Student ID to remove: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        boolean removed = students.removeIf(student -> student.getId() == id);

        if (removed) {
            System.out.println("Student removed successfully!\n");
        } else {
            System.out.println("No student found with that ID.\n");
        }
    }

    public void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No students available.\n");
            return;
        }
        System.out.println("\n--- Student List ---");
        for (Student student : students) {
            System.out.println(student);
        }
        System.out.println();
    }

    public void start() {
        while (true) {
            System.out.println("1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. Display Students");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> removeStudent();
                case 3 -> displayStudents();
                case 4 -> {
                    System.out.println("Exiting program...");
                    return;
                }
                default -> System.out.println("Invalid choice! Try again.\n");
            }
        }
    }

    public static void main(String[] args) {
        Main sm = new Main();
        sm.start();
    }
}
