import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class CharacterStream {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Enter file name: ");
        String fileName = scanner.nextLine();
        
        System.out.println("Choose an operation:");
                System.out.println("1 for Write");
                System.out.println("2 for Read");
        int choice = scanner.nextInt();
        scanner.nextLine(); 
        
        switch (choice) {
            case 1:
                System.out.println("Enter text to write: ");
                String data = scanner.nextLine();
                try (FileWriter writer = new FileWriter(fileName)) {
                    writer.write(data);
                    System.out.println("Data written to file successfully.");
                } catch (IOException e) {
                    System.out.println("An error occurred while writing the file "+ e.getMessage() );
                }
                break;
            
            case 2:
                try (FileReader reader = new FileReader(fileName)) {
                    int character;
                    System.out.print("Data read from file: ");
                    while ((character = reader.read()) != -1) {
                        System.out.print((char) character);
                    }
                    System.out.println();
                } catch (IOException e) {
                    System.out.println("An error occurred while reading the file: " + e.getMessage());
                }
                break;
            
            default:
                System.out.println("Invalid choice!");
        }
        
        scanner.close();
    }
}
