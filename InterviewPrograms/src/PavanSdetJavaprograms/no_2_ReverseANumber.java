package PavanSdetJavaprograms;

public class no_2_ReverseANumber {

	public static void main(String[] args) {
		int givennum=264128;
		
		
		StringBuffer buffer=new StringBuffer();
		buffer.append(Integer.toString(givennum));
		buffer=buffer.reverse();
				
		String reverse=buffer.toString();
		
		int finalval=Integer.parseInt(reverse);
		System.out.println(finalval);

	}

}
