package interviewPrograms;

import java.util.Scanner;

public class ReverseANumber {

	public void reversenum() {
		int givennumber=0;
		int reversednum=0;

		//Scanner - To get input from user
		System.out.println("Enter your number: ");
		
		Scanner scanner=new Scanner(System.in);
		givennumber=scanner.nextInt();
		
		
		while (givennumber!=0) {			
		reversednum=reversednum*10;
		reversednum=reversednum+givennumber%10;
		givennumber=givennumber/10;
		}
		
		System.out.println(reversednum);
		
		
	}
	
	public static void main(String[] args) {

		ReverseANumber reverseANumber=new ReverseANumber();
		reverseANumber.reversenum();
	}

}
