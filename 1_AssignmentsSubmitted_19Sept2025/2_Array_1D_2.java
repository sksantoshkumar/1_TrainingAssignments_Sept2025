package topic_array;
public class Array_1D_2 {
	public static void main(String[] args) {

		int[] numbers = {5, 2, 9, 1, 7};
		int greatest=numbers[0];
		
		// a = 0, 1, 2, 3, 4
		// numbers[a] = 5, 2, 9, 1, 7
		// if : f,f, t, f, f
		// greatest = 5, 9
		
		for(int a = 0;a<=4;a++)  
		{
			  if(numbers[a]>greatest)
				  greatest = numbers[a];

		}
		System.out.println(" Greatest Number : " + greatest);		
	}
}