package PavanSdetJavaprograms;

public class no_25_RemoveWhiteSpacesString {

	public static void main(String[] args) {
		String givenString=" Hot e l Tr an syl v a n  i a a 	";
		String finalString="";

		finalString= givenString.replace(" ", "");

		System.out.println(finalString);


	}

}
