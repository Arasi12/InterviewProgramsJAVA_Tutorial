package rRevise;

import java.util.Iterator;
import java.util.Scanner;

public class FloydTriangle {

	public void floydwithStar() {
		System.out.println("Enter Number of lines:");
		Scanner scanner=new Scanner(System.in);
		int nooflines=scanner.nextInt();
				
		for(int row=0;row<nooflines;row++) {
			for(int column=0;column<=row;column++) {
				System.out.print("* ");
			}
			System.out.println();
		}
		
	}
	
	public void floydwithNumbers() {
		System.out.println("Enter Number of lines:");
		Scanner scanner=new Scanner(System.in);
		int nooflines=scanner.nextInt();
		
		int count=1;
		
		for(int row=0;row<nooflines;row++) {
			for(int column=0;column<=row;column++) {
				System.out.print(count+" ");
				count++;
			}
			System.out.println();			
		}
		
	}
	
	public void diamondtriangle() {
		int n = 5; // Number of rows for the top half

        // Print the top half of the diamond (upright pyramid)
        for (int i = 1; i <= n; i++) {
            // Print leading spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            // Print stars
            for (int k = 1; k <= 2 * i - 1; k++) {
                System.out.print("*");
            }
            System.out.println(); // Move to the next line
        }

        // Print the bottom half of the diamond (inverted pyramid)
        for (int i = n - 1; i >= 1; i--) {
            // Print leading spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            // Print stars
            for (int k = 1; k <= 2 * i - 1; k++) {
                System.out.print("*");
            }
            System.out.println(); // Move to the next line
        }

	}
	
	public void pyramidtriangle() {
		int rows = 5;
		// Outer loop for each row
        for (int i = 1; i <= rows; i++) {
            // Inner loop to print leading spaces
            // (rows - i) spaces for each row to center the pyramid
            for (int j = 1; j <= rows - i; j++) {
                System.out.print(" ");
            }

            // Inner loop to print stars
            // (2 * i - 1) stars for each row to form the pyramid shape
            for (int k = 1; k <= (2 * i - 1); k++) {
                System.out.print("*");
            }

            // Move to the next line after each row
            System.out.println();
        }
	}
	
	public void test() {
		int givenlines=8;
		
		for(int i=1;i<=givenlines;i++) {
			for(int j=1;j<=givenlines-i;j++) {
				System.out.print(" ");
			}
			for(int k=1;k<=(i*2-1);k++) {
				System.out.print("*");
			}
			System.out.println();
		}
		//second half
		for(int i=givenlines-1;i>=1;i--) {
			for(int j=1;j<=givenlines-i;j++) {
				System.out.print(" ");
			}
			for(int k=1;k<=(i*2-1);k++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}
	
	public static void main(String[] args) {
		FloydTriangle obj=new FloydTriangle();
		obj.test();
	}

}
