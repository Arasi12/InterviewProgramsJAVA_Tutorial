package PavanSdetJavaprograms;

public class no_28_reverseEachWordinString {

	public static void main(String[] args) {
		String givenString="Penguins of madagascar in Island";
		String reverseString="";
		
		// Solution
		String[] strarray=givenString.split(" ");
		
		StringBuffer temp=new StringBuffer();
		
		for (int i=0;i<strarray.length;i++) {
			
			temp.setLength(0);
			temp=temp.append(strarray[i]);
			temp=temp.reverse();
			//System.out.println("Rev :"+temp);
			
			strarray[i]=temp.toString();

			
		}
		
		for (String s : strarray) {
			//System.out.print(string + " ");
			reverseString=reverseString+s+" ";
		}

		System.out.println(reverseString);
		
	}

}
