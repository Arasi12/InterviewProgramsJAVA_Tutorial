package PavanSdetJavaprograms;

public class no_15_EvenOddNumbers_Array {

	public static void main(String[] args) {
		int[] givenarr= {1,5,12,3,2,6,7,2};

		System.out.println(givenarr.length);

		for (int i=0;i<givenarr.length;i++) {
			if(givenarr[i]%2==0) {				
				System.out.println("Even :"+givenarr[i]);
			}else {
				System.out.println("Odd :"+givenarr[i]);
			}
		}




	}

}
