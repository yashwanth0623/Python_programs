import java.util.Scanner;

public class Mval {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int size = sc.nextInt(); 
        int[] arr = new int[size];
        System.out.println("Enter the elements:");
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }
        int mval = arr[0];
        int mi = 0;
        
        for (int i = 1; i < size; i++) {
            if (arr[i] > mval) {
                mval = arr[i];
                mi = i;
            }
        }
        System.out.println("Maximum value: " + mval);
        System.out.println("Index of maximum value: " + mi);
        
        sc.close();
    }
}
