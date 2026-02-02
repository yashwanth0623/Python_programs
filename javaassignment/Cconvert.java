import java.util.Scanner;

public class Cconvert {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Which currency you have?");
		System.out.println("1.Dollar");
		System.out.println("2.Rupee");		
		System.out.println("3.Yen");
        int from=sc.nextInt();
		
		System.out.println("To which currency you want to convert? ");
		System.out.println("1.Dollar");
		System.out.println("2.Rupee");		
		System.out.println("3.Yen");
		int to=sc.nextInt();
		System.out.println("Enter the value to convert:");
		double value=sc.nextDouble();
		int opr = 0;
		if(from==1 && to==1 ||from==2 && to==2 || from==3 && to==3) {
			System.out.println("Same currency is converted ,converted value is: "+ value);
		}
		if(from==1 && to==2) {
			opr=1;
		}else if(from==1 && to==3) {
			opr=2;
		}
		
		if(from==2 && to==1) {
			opr=3;
		}else if(from==2 && to==3) {
			opr=4;
		}
		
		if(from==3 && to==1) {
			opr=5;
		}else if(from==3 && to==2) {
			opr=6;
		}
		
		double res = 0;
		switch(opr) {
		     case 1:res=value*87.20;
		            System.out.println(value+"$ is "+res+"INR");
		                break;
		     case 2:res=value*149.85;
		                System.out.println(value+"$ is "+res+" YEN");
		     			break;
		     case 3:res=value/87.20;
		             System.out.println(value+"INR is "+res+" $");
		     			break;
		     case 4:res=value*1.72;
                    System.out.println(value+"INR is "+res+" YEN");
     			     break;
		     case 5:res=value/149.85;
                    System.out.println(value+"YEN is "+res+"INR ");
			       break;
		     case 6:res=value/1.72;
                    System.out.println(value+"YEN is "+res+" INR");
			        break;
		     default:System.out.println("Enter a valid operator");
		     			break;
					}
		sc.close();

	}

}

