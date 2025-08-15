package rRevise;

import java.util.Iterator;

public class ReverseNumberString {

	String givenString="Arima";
	
	int givennum=501423;
	
	public void ReverseNumber() {
		String givenString=Integer.toString(givennum);
		StringBuilder sBuilder=new StringBuilder();
		sBuilder.append(givenString);
		String reverseString=sBuilder.reverse().toString();
		int reversedNum=Integer.parseInt(reverseString);

		System.out.println(reversedNum);
	}
	
	
//	public static void main(String[] args) {
//		ReverseNumberString obj= new ReverseNumberString();
//		obj.ReverseNumber();
//	}

	public static void main(String[] args) {
		String givenString="Marcelona";
		String reversedString="";
		
		for(int i=givenString.length()-1;i>=0;i--) {			
			reversedString=reversedString+givenString.charAt(i);
		}
		
		System.out.println("Reversed String: "+reversedString);
	}
	
	
	public void ReverseString() {
		StringBuilder sBuilder=new StringBuilder();
		sBuilder.append(givenString);
		String reversedString=sBuilder.reverse().toString();
		System.out.println(reversedString);
		
		}
}
