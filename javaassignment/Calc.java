import java.util.Scanner;

public class Calc {
public static void main(String[] args) {
Scanner sc= new Scanner(System.in);
System.out.println("Enter the First number");
double a=sc.nextDouble();
System.out.println("Enter the second number");
double b=sc.nextDouble();
System.out.println("Enter the operator(+,-,*,/)");
char opr=sc.next().charAt(0);
double res = 0;
switch(opr) {
     case '+':res=a+b;
                break;
     case '-':res=a+b;
     			break;
     case '*':res=a+b;
     			break;
     case '/':
    	 	if(b==0) {
    	 		System.out.println("Divison with zero is not posible");
    	 	}else {
    	 		res=a+b;
    	 	}
    	 		break;
     default:System.out.println("Enter a valid operator");
     			break;
			}
System.out.println("Result is "+res);
sc.close();
}
}