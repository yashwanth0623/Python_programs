import java.util.Scanner;

public class FstChar {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        char fst=name.charAt(0);
        if (!name.isEmpty()) {
            System.out.println("First character of your name: " + fst );
        } else {
            System.out.println("Enter your name again.");
        }
        scanner.close();
    }
}
