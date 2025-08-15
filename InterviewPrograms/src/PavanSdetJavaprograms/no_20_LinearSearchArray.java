package PavanSdetJavaprograms;

public class no_20_LinearSearchArray  {

	public static void main(String[] args) {
		int[] arr=  {10,11,12,14,15,16,17};
		int searchele=12;
		boolean flag=false;
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==searchele) {
				System.out.println("Element found");
				flag=true;
			}
		}

		if(flag==false) {
			System.out.println("Element not found");
		}
	}

}
