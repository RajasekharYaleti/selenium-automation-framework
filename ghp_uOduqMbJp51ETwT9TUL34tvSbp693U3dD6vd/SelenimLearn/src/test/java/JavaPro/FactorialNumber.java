package JavaPro;

import java.util.Scanner;

public class FactorialNumber {

	public static void main(String[] args) {
     
		Scanner in = new Scanner(System.in);
		
		System.out.println("Enter number which you want factorial ");
		
		int num = in.nextInt();
		
		for(int i=num-1; i>0; i--) {
			num = num*i;
		
			}
		System.out.println("Factorial number is: "+num);

	}

}
