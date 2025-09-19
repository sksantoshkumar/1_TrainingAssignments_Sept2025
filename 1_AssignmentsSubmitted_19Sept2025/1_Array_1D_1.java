package topic_array;

public class Array_1D_1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// index : 0 to 4
		int[] numbers = {5, 2, 9, 11, 7};
		
		// OR 
		
		int[] n = new int[7];  // 7. index : 0 to 6
		
		n[0] = 100;
		n[2] = 66;
		

        int max = numbers[0], min = numbers[0];

        // enhanced for loop
        for (int num : numbers) {
            if (num > max) max = num; // 5, 9
            if (num < min) min = num; // 2, 1
            //   7 < 1 
        }

        System.out.println("Maximum: " + max);//numbers[7]);
        System.out.println("Minimum: " + min);
    }


	}
