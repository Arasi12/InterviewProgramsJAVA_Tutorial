package PavanSdetJavaprograms;

public class no_26_OccuranceOfCharInString {

	public static void main(String[] args) {
		String givenString="Penguins of madagascar in Brooklyn Nine nine";
		char occurChar='n';
		
		//solution
		int count=0;
		givenString=givenString.toLowerCase();
		
		for(int i=0;i<givenString.length();i++) {
			if(givenString.charAt(i)==occurChar) {
				count=count+1;
			}
		}
		
		
		System.out.println("Occurance of character "+occurChar+" : "+count);
		
		
	}

}
