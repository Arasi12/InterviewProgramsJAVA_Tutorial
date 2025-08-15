package interviewPrograms;

import java.util.Scanner;

public class Trianglepattern {
	//Print Floyd Triangle

	public void Floydtriangele() {

		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter number of lines: ");
		int numberoflines= scanner.nextInt();
		
		int row,column=0;
		
		for(row=0;row<numberoflines;row++) {			
			for(column=0;column<=row;column++) {
				System.out.print("*");
			}
			System.out.println();
		}
		
		
	}
	
	public void number() {
		
		int row,column;
		int startingnumber=1;
		int Endinglimit=5 ;
		for(row=0;row<Endinglimit;row++) {
			for(column=0;column<=row;column++) {
				System.out.print(startingnumber+" ");
				startingnumber=startingnumber+1;
			}
			System.out.println();
		}
		
	}


	public static void main(String[] args) {
		Trianglepattern pTrianglepattern=new Trianglepattern();
	//	pTrianglepattern.Floydtriangele();
		pTrianglepattern.number();
	}

}
