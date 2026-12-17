import java.util.Scanner;

class Student {
    String usn, name, branch, phone;

    Student(String usn, String name, String branch, String phone) {
        this.usn = usn;
        this.name = name;
        this.branch = branch;
        this.phone = phone;
    }

    void display() {
        System.out.printf("%-15s %-22s %-15s %s%n",
                          usn, name, branch, phone);
    }
}

public class StudentDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Number of students: ");
        int n = sc.nextInt();
        sc.nextLine();
        Student[] students = new Student[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Student " + (i + 1));
            System.out.print("USN: ");
            String usn = sc.nextLine();
            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("Branch: ");
            String branch = sc.nextLine();
            System.out.print("Phone: ");
            String phone = sc.nextLine();
            students[i] = new Student(usn, name, branch, phone);
        }

        System.out.printf("%-15s %-22s %-15s %s%n",
                          "USN", "NAME", "BRANCH", "PHONE");
        for (Student s : students) s.display();
    }
}
