package PavanSdetJavaprograms;

public class no_5_PalindromeString {

	public static void main(String[] args) {

		String givenString="MalayalaM";
		
		StringBuffer buffer1=new StringBuffer();
		buffer1.append(givenString);
		
		//StringBuffer buffer2=new StringBuffer();
		buffer1=buffer1.reverse();
		String reversed=buffer1.toString();
		
		System.out.println(givenString + " "+reversed );
		
		if (givenString.equals(reversed)) {
			System.out.println( givenString+" is a Palindrome");
		}else {
			System.out.println( givenString +" is Not a Palindrome");
		}
		
		
		

	}

}
