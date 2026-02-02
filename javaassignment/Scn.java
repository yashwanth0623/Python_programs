import java.util.Scanner;

public class Scn {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Are you a student? (true/false): ");
        boolean isStudent = scanner.nextBoolean();  

        System.out.println("Student status: " + isStudent);

        scanner.close();
    }
}
