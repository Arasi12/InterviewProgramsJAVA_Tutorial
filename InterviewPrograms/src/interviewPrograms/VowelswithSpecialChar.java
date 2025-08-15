package interviewPrograms;
import java.util.Iterator;

public class VowelswithSpecialChar {

	public	String givenString="I Miss Mahindra Singh Dhoni";


	public void replaceVowelsmethod1() {

		char[] vowelsarray= {'a','e','i','o','u','A','E','I','O','U'};

		for (int i = 0; i < givenString.length(); i++) {
			//System.out.println(givenString.charAt(i));

			for (int j = 0; j < vowelsarray.length; j++) {   

				if (givenString.charAt(i)==vowelsarray[j]) {
					//System.out.println(givenString.charAt(i));
					givenString=	givenString.replace(givenString.charAt(i), '*');
				}
			}
		}

		
		System.out.println(givenString);
	}

	
	public void Method2() {
		
		char[] chararray=givenString.toCharArray();
		
		for(int i=0;i<chararray.length;i++) {
			
			if(chararray[i]=='a' || chararray[i]=='e' || chararray[i]=='i' || chararray[i]=='o'
					|| chararray[i]=='u' || chararray[i]=='A' || chararray[i]=='E' ||
					chararray[i]=='I' || chararray[i]=='o' || chararray[i]=='U')
			{
				chararray[i]='*';
			}
		}
		
		System.out.println(chararray);
		
	}
	
	
	public void usingRegularExpression() {
		
		String replacedString= givenString.replaceAll("[aeiouAEIOU]", "*");
		System.out.println("Using Reg Expression : "+replacedString);
		
		
		
	}
	
	public static void main(String[] args) {

		VowelswithSpecialChar vowel= new VowelswithSpecialChar();
		//vowel.replaceVowelsmethod1();
		//vowel.Method2();
		vowel.usingRegularExpression();
		
	}


}
