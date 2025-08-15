package rRevise;

import java.util.Random;

import org.apache.commons.lang3.RandomStringUtils;

public class TESTALL {

	@SuppressWarnings("deprecation")
	public static void main(String[] args) {
	
		Random random=new Random();
		
		//Number
		int number1;		
		number1=random.nextInt(600);
		System.out.println(number1);
		
		//double
		double number2;
		number2=random.nextDouble();
		System.out.println(number2);
		
		//Random String
		String charset= "abcdefghijklmnopqrstuvwxyz";
		String randomString=""; 
		
		for(int i=0;i<=10;i++) {
			randomString=randomString+ charset.charAt(random.nextInt(charset.length()));
		}
		
		System.out.println(randomString);
	}

}
