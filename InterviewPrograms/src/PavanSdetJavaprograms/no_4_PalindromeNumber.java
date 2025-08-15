package PavanSdetJavaprograms;

import java.util.Scanner;



public class no_4_PalindromeNumber {

	public void method1(int num) {
		int orgnum=num;
		int rev=0;

		while(num!=0) {
			rev=rev*10 + num%10;
			num=num/10;
		}

		// System.out.println(num);


		if(rev==orgnum) {
			System.out.println(orgnum+" is Palindrome number");
		}else {
			System.out.println(orgnum+" is not Palindrome number");
		}

	}

	public void method2(int num) {
		String givenString=Integer.toString(num);
		StringBuffer stringBuffer=new StringBuffer();
		stringBuffer.append(givenString);
		System.out.println(stringBuffer);
		
		String reverseString=stringBuffer.reverse().toString();
		System.out.println(reverseString);
		
		if(givenString.equals(reverseString)) {
			System.out.println(givenString+" is a Palindrome");
		}else {
			System.out.println(givenString+" is Not a Palindrome");
		}
		
	}


	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter a number:");
		int num	=scanner.nextInt();

		no_4_PalindromeNumber number=new no_4_PalindromeNumber();
		//	number.method1(num);
		number.method2(num);

	}}
