package PavanSdetJavaprograms;

public class no_3_reverseAString {

	public static void main(String[] args) {
		String givenString="Jake Peralta";
		
		//method 1
		StringBuffer sBuffer=new StringBuffer();
		sBuffer.append(givenString);
		
		sBuffer=sBuffer.reverse();
		System.out.println(sBuffer);
		
		
		//method 2
		System.out.println("-------------");
		for(int i=givenString.length()-1;i>=0;i--) {
			System.out.print(givenString.charAt(i));
		}

	}

}
