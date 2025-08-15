package interviewPrograms;
import java.util.Scanner;

public class FindMyPosition {

	public static void main(String[] args) {

		// ASCII -> 97 ->A ; 65->A
		
		Scanner scanner=new Scanner(System.in);

		System.out.println("Enter your Character : ");

		char givenchar	=scanner.next().charAt(0);

		givenchar=Character.toLowerCase(givenchar);
		
		System.out.println(givenchar);
		
		int asciivalue=(int)givenchar;
		int position=asciivalue-96;
		
		
		System.out.println("Position Of Character : "+position);
		
	}

}
