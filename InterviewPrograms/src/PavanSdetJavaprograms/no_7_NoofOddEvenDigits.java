package PavanSdetJavaprograms;

public class no_7_NoofOddEvenDigits {

	public static void main(String[] args) {

		int givennum=1234567;
		
		//soultion
		int evencount=0;
		int oddcount=0;
		
		String givenString=Integer.toString(givennum);
		
		char[] chararray=givenString.toCharArray();
		
		for (char c : chararray) {
			int temp=Character.getNumericValue(c);
			if(temp%2==0) {
				evencount=evencount+1;
			}else {
				oddcount=oddcount+1;
			}
		}
		
		
		System.out.println("Odd count: "+oddcount);
		System.out.println("Even count: "+evencount);
		

	}

}
