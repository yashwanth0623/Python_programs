import java.util.Scanner;

public class ATMDispenser {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] denominations = {2000, 500, 200, 100}; // Available notes in ATM

        System.out.println("Welcome to ATM");
        System.out.println("1. Withdraw Cash");
        System.out.println("2. Exit");
        System.out.print("Enter your choice: ");
        
        int choice = scanner.nextInt();

        switch (choice) {
            case 1:
                System.out.print("Enter withdrawal amount (multiples of 100): ");
                int amount = scanner.nextInt();

                if (amount % 100 != 0) {
                    System.out.println("Invalid amount! Please enter multiples of 100.");
                } else {
                    System.out.println("Dispensing cash...");
                    int remainingAmount = amount;

                    for (int note : denominations) {
                        if (remainingAmount >= note) {
                            int count = remainingAmount / note;
                            remainingAmount %= note;
                            System.out.println(note + " x " + count);
                        }
                    }

                    if (remainingAmount == 0) {
                        System.out.println("Please collect your cash.");
                    } else {
                        System.out.println("Unable to dispense the exact amount.");
                    }
                }
                break;

            case 2:
                System.out.println("Thank you for using the ATM.");
                break;

            default:
                System.out.println("Invalid choice. Please try again.");
        }

        scanner.close();
    }
}
