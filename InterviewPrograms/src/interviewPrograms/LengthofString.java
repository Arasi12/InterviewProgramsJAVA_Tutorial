package interviewPrograms;

public class LengthofString {

	public static void main(String[] args) {
		
		String givenString="Mohanprasath.S";
		
		char[] chararray=givenString.toCharArray();
		
		int count=0;
		for (char c : chararray) {
			count++;
		}
		
		System.out.println(count);
		
	}

}
