package interviewPrograms;
public class UpperLowerConversion {

	
	
	public static void main(String[] args) {
		
		// A- Z Ascii value -> 65 to 90
		// a-z Ascii value -> 97 to 122
		
		String giveString="I love IndDiA DiVaSMXs";

		char[] chararray=giveString.toCharArray();

		for(int i=0;i<chararray.length;i++) {
			//System.out.println(givenarray[i]);
			if(chararray[i]>=97 && chararray[i]<=122) {

				chararray[i]= (char) (chararray[i]-32);

			}
		}

		System.out.println(chararray);

	}

}
