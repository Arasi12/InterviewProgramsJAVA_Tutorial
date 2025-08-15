package interviewPrograms;
public class ExtractNumbersfromString {

	String givenString="learn123 automation844 online2688";
	
	public void extractnumber() {
		
		int count=0;

		for(int i=0;i<givenString.length();i++) {
		
			char charactertemp=givenString.charAt(i);
			
			if(Character.isDigit(charactertemp)) {
				System.out.println(charactertemp);
				count=count+Character.getNumericValue(charactertemp);
				//System.out.println(count);
			}	
		}
		
		System.out.println("Output : "+count);
		
	}
	
	
	
	public static void main(String[] args) {
	ExtractNumbersfromString extractNumbersfromString=new ExtractNumbersfromString();
	extractNumbersfromString.extractnumber();

	}

}
