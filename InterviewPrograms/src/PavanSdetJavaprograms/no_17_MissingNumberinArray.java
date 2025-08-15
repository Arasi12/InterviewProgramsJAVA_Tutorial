package PavanSdetJavaprograms;import java.io.InterruptedIOException;
import java.util.Arrays;

public class no_17_MissingNumberinArray {

	public static void main(String[] args) {
		int[] arr=  {10,11,12,14,16,15,17};
//			Arrays.sort(arr);	
//			for (int i : arr) {
//				System.out.println(i);
//			}
		int missing=0;
		
		int min=arr[0];
		int max=arr[0];
		
		for (int i : arr) {
			if(i<min) {
				min=i;
			}
		}
		
		for (int i : arr) {
			if(i>max) {
				max=i;
			}
		}
		
		System.out.println("Min :" +min+" Max: "+max);
		
		int sum1=0;
		int sum2=0;
		
		for (int i : arr) {
			sum1=sum1+i;			
		}
		
		
		for(int i=min;i<=max;i++ ) {
			sum2=sum2+i;
		}
		
		System.out.println(sum1 + " "+sum2);
		missing=sum2-sum1;
		System.out.println("Missing Value : "+missing);
		
	}

}
