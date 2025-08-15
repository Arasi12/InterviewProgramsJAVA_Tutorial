package PavanSdetJavaprograms;

import java.util.Scanner;

public class no_11_PrimeOrNot {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter a Number:");
		int Given=scanner.nextInt();

		int factor=0;

		if(Given>1) {			
			for(int i=1;i<=Given;i++) {
				if(Given%i==0) {
					factor=factor+1;
				}
			}
			if(factor==2) {
				System.out.println(Given+" : Is a Prime Number");
			}else {
				System.out.println(Given+" : Is Not a Prime Number");
			}
		}else {
			System.out.println(Given+" : Is Not a Prime Number");
		}


	}
}
