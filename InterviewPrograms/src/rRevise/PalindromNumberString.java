package rRevise;

public class PalindromNumberString {

	public void PalNum() {
		String givenString="madam";
		
		StringBuffer sBuffer=new StringBuffer();
		sBuffer.append(givenString);
		sBuffer=sBuffer.reverse();
		String reverseString=sBuffer.toString();
		
		if(givenString.equals(reverseString)) {
			System.out.println("Given String is a Palindrome");
		}
		else {
			System.out.println("Given String is Not a Palindrome");
		}

	}
	
	public void PalString() {
		
	}
	
	public static void main(String[] args) {
		PalindromNumberString pal=new PalindromNumberString();
		pal.PalNum();

	}

}
