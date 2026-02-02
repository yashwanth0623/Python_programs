import java.util.Scanner;
public class TempConverter {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the value to convert");
		double a=sc.nextDouble();
		System.out.println("Enter :");
		System.out.println("1.To convert celsius to fahrenheit");
        System.out.println("2.To convert celsius to kelvin");
		System.out.println("3.To convert fahrenheit to celsius");
        System.out.println("4.To convert fahrenheit to kelvin");
        System.out.println("5.To convert kelvin to celsius");
        System.out.println("6.To convert kelvin to fahrenheit");       
		int opr=sc.nextInt();
		double res = 0;
		switch(opr) {
		     case 1:res= (a* 9/5) + 32 ;
		     System.out.println(a+" celsius is "+res+" fahrenheit");
		                break;
            case 2:res= a+ 273.15 ;
            System.out.println(a+" celsius is "+res+" kelvin");
                        break;
		     case 3:res=(a-32) * 5/9;
		     System.out.println(a+" fahrenheit is "+res+" celsius");
		     			break;
            case 4:res=(a - 32)*5/9 + 273.15;
            System.out.println(a+" fahrenheit is "+res+" kelvin");
                        break;
            case 5:res= a- 273.15 ;
            System.out.println(a+" kelvin is "+res+" celsius ");
                        break;
            case 6:res=(a - 273.15) * 9/5 + 32 ;
            System.out.println(a+"kelvin is "+res+" fahrenheit");
                        break;
		     default:System.out.println("Enter a valid!!!");
		     			break;
					}
		
		sc.close();

	}

}
