package interviewPrograms;
public class CountNumberofVowels {

	public static void main(String[] args) {
		String givenString="Alice SweetiePie";

		int count=0;
		
		
		for(int i=0;i<givenString.length();i++) {
			
			if(givenString.charAt(i)=='a' || givenString.charAt(i)=='e' || givenString.charAt(i)=='i'
					|| givenString.charAt(i)=='o' || givenString.charAt(i)=='u' || givenString.charAt(i)=='A'
					|| givenString.charAt(i)=='E' || givenString.charAt(i)=='I' || givenString.charAt(i)=='O'
					|| givenString.charAt(i)=='U') {
				count=count+1;
			}
			
		}
		
		System.out.println("No of vowels in given string : "+ count);
		
	}

}
