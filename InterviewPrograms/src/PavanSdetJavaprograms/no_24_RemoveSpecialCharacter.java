package PavanSdetJavaprograms;

public class no_24_RemoveSpecialCharacter {

	public static void main(String[] args) {
		String givenString="A %vfddg^^*gfdg&(@hgf#$@h89$%#~";
		
		givenString=givenString.replaceAll("[^A-Za-z0-9]", "");
		
		System.out.println(givenString);
	}

}
