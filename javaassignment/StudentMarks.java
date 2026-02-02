import java.util.*;

class Student {
    String name, usn;
    int ia1, ia2, ia3;
    double average;

    public Student(String name, String usn, int ia1, int ia2, int ia3) {
        this.name = name;
        this.usn = usn;
        this.ia1 = ia1;
        this.ia2 = ia2;
        this.ia3 = ia3;
        this.average = calAvg(ia1, ia2, ia3);
    }

    private double calAvg(int ia1, int ia2, int ia3) {
        int minMark = Math.min(ia1, Math.min(ia2, ia3));
        return (ia1 + ia2 + ia3 - minMark) / 2.0;
    }

    public void display() {
        System.out.println("Name: " + name);
        System.out.println(" USN: " + usn );
        System.out.println("IA1: " + ia1 );
        System.out.println("IA2: " + ia2 );
        System.out.println("IA3: " + ia3 );
        System.out.println(" Avg: " + String.format("%.2f", average));

    }
}

public class StudentMarks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student[] students = new Student[10];

        for (int i = 0; i < 10; i++) {
            System.out.println("Enter details for Student " + (i + 1) + ":");
            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("USN: ");
            String usn = sc.nextLine();
            System.out.print("IA1 Marks: ");
            int ia1 = sc.nextInt();
            System.out.print("IA2 Marks: ");
            int ia2 = sc.nextInt();
            System.out.print("IA3 Marks: ");
            int ia3 = sc.nextInt();
            sc.nextLine(); 
            
            students[i] = new Student(name, usn, ia1, ia2, ia3);
        }

        System.out.println("\nStudent Records:");
        for (Student student : students) {
            student.display();
        }

        sc.close();
    }
}
