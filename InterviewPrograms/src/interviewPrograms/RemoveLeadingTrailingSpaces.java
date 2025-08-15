package interviewPrograms;
public class RemoveLeadingTrailingSpaces {

	public static void main(String[] args) {
		String givenString="	Hello World !!	";
		
		
		//using Trim function
		System.out.println("Trim Function :"+givenString.trim());
		
		
		// Using Strip function
		
		System.out.println(givenString.strip());
		System.out.println(givenString.stripLeading());
		System.out.println(givenString.stripTrailing());
		
		//Regular Expression
		System.out.println(" \n\nUsing Regular Expression");
		
		//Leading and Trailing
		System.out.println(givenString.replaceAll("^[ \t]+|[ \t]+$", ""));
		
	
		//Leading 
		System.out.println(givenString.replaceAll("^[ \t]", ""));
				
		//Trailing 
		System.out.println(givenString.replaceAll("[ \t]+$", ""));
						
	}

}
