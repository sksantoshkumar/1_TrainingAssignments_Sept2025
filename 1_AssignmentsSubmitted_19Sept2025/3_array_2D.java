package topic_array;

import java.util.Scanner;

public class array_2D {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[][] fact_array = new int[5][2];
		Scanner input = new Scanner(System.in);
				
		int num,fact=1;
		
		System.out.println("Enter the number, whose factorial needs to be calculated ;");
		num = input.nextInt();
		
		// 5! = 5 * 4 * 3 * 2 * 1 = 120
		
		for(int i=1;i<=num;i++)
			fact = fact * i;
		
		System.out.println("The factorial of " + num + " is " + fact);
	
	}
}