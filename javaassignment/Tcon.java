import java.util.Scanner;
public class Tcon {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the value to convert");
		double a=sc.nextDouble();
		System.out.println("Enter :");
		System.out.println("1.To convert celsius to fahrenheit");
		System.out.println("2.To convert fahrenheit to celsius");
		int opr=sc.nextInt();
		double res = 0;
		switch(opr) {
		     case 1:res= (a* 9/5) + 32 ;
		     System.out.println(a+" celsius is "+res+"fahrenheit");
		                break;
		     case 2:res=(a-32) * 5/9;
		     System.out.println(a+" fahrenheit is "+res+"celsius");
		     			break;
		     default:System.out.println("Enter a valid!!!");
		     			break;
					}
		
		sc.close();

	}

}
