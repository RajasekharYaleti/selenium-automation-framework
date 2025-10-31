package JavaPro;

import java.util.Scanner;

public class SwappingTwoNumbers {

	public static void main(String[] args) {
		
		Scanner in = new Scanner(System.in);
		System.out.println("Enter 1st number");
		int a = in.nextInt();
		System.out.println("Enter 2nd number");
		int b = in.nextInt();
		System.out.println("Enter number before swapping a="+a+" and b="+b);
		
		int x=a;
		a=b;
		b=x;
		System.out.println("Enter the number after Swapping a="+a+" and b="+b);
		
		

	}

}
