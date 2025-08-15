package interviewPrograms;
public class ArrayContainsElementorNot {

	public static void main(String[] args) {

		int[] array1= {2,5,8,6,7,0,9};
		int numbertofind=7;
	
		boolean result=false;
		
		
		for(int i=0;i<array1.length;i++) {
			//System.out.println(array1[i]);
			if (array1[i]==numbertofind) {
				result=true;
				System.out.println(array1[i]);
				break;
			}
		}
		
	
		if(result==true) {
			System.out.println("given number "+numbertofind + " Is present in Array");
		}else {
			System.out.println("Not Found");
		}
		
	}

}
