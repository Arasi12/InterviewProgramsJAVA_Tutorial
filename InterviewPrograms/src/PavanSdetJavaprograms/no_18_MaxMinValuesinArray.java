package PavanSdetJavaprograms;

public class no_18_MaxMinValuesinArray {

	public static void main(String[] args) {
		int[] arr1= {10,50,130,95,77};

		int max=arr1[0];
		
		for(int i=0;i<arr1.length;i++) {
			if(arr1[i]>max) {
				max=arr1[i];
			}
		}
		
		System.out.println("Max Value: "+max);
		
		int min=arr1[0];
		
		for(int i=0;i<arr1.length;i++) {
			if(arr1[i]<min) {
				min=arr1[i];
			}
		}
		
		System.out.println("Min Value: "+min);
		
		
	}

}
