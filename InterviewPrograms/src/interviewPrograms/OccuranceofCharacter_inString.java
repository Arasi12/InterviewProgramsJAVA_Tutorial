package interviewPrograms;import java.util.Iterator;

public class OccuranceofCharacter_inString {

	public String givenString="Mohan prasathSS";

	public void usingIteration() {		

		String lowerCaseString = givenString.toLowerCase();

		char checkchar='s';

		char[] chararray1=lowerCaseString.toCharArray();


		int count=0;

		for(int i=0;i<chararray1.length;i++) {
			if(chararray1[i]==checkchar) {
				count=count+1;
			}
		}

		System.out.println("Using Iteration Count : "+count);

	}

	public void UsingWithoutIteration() {

		String lowercaseString= givenString.toLowerCase();

		int stringcountbefore=	lowercaseString.length();
		System.out.println("Before count "+stringcountbefore);
		String checkchar="s";

		String newstringString=	lowercaseString.replaceAll(checkchar, "");

		System.out.println(newstringString);
		int stringcountafter=	newstringString.length();

		System.out.println("Count without using Iteration : "+stringcountafter);

		int finalcount =stringcountbefore-stringcountafter;
		System.out.println("Occurance : "+finalcount);
	}

	public static void main(String[] args) {

		OccuranceofCharacter_inString occur= new OccuranceofCharacter_inString();

		//occur.usingIteration();

		occur.UsingWithoutIteration();


	}

}
