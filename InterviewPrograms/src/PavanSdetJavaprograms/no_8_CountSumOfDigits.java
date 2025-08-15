package PavanSdetJavaprograms;

public class no_8_CountSumOfDigits {

	public static void main(String[] args) {
		int given=32111;
		
		// soultion
		String givenString=Integer.toString(given);
		int total=0;
		char[] chararr=givenString.toCharArray();
		
		
		
		for(int i=0;i<chararr.length;i++) {
			int temp=Character.getNumericValue(chararr[i]);
			total=total+temp;
		}
		
		System.out.println("Total :"+total);

	}

}
