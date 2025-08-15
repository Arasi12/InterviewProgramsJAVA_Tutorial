package interviewPrograms;
public class findMissingAlphabet {

	public static void main(String[] args) {
	
		String givenString="cd  e ab";
		givenString=	givenString.replaceAll(" ", "");
		givenString=	givenString.toLowerCase();
		System.out.println(givenString);
		
		
		String alphabet= "abcdefghijklmnopqrstuvwxyz";
		char[] charalpha=alphabet.toCharArray();
		System.out.println(charalpha);
		
		String outputString="";
		
		
			for(int j=0;j<charalpha.length;j++) {
			if((givenString.indexOf(charalpha[j])) == -1){
				outputString=outputString+charalpha[j];
				
			}
		}
		
		
		System.out.println("Missing Characters: "+outputString);
		

		
	}

}
