package PavanSdetJavaprograms;

import java.util.Iterator;

public class no_14_SumofElementArray {

	public static void main(String[] args) {
		int[] array1= {1,2,3,4,1};

		int sum=0;
		
		for (int i : array1) {
			System.out.println("I: "+i);
			sum=sum+i;
		}
		
		System.out.println("Sum: "+sum);
		
	}

}
