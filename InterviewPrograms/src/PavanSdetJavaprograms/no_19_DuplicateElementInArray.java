package PavanSdetJavaprograms;

public class no_19_DuplicateElementInArray {

	String[] array1= {"C","C++","Java","Python","PHP","Python"};
	boolean flag=false;
	
	public void method1() {
		
		for(int i=0;i<array1.length;i++) {
			for(int j=i+1;j<array1.length;j++) {
				if(array1[i].equals(array1[j])) {
					System.out.println(array1[i]+ " : is the Duplicate Element");
					flag=true;
				}
			}
		}
		
		if(flag==false) {
			System.out.println("Duplicate element not found");
		}
		
	}
	
	
	
	public static void main(String[] args) {
		no_19_DuplicateElementInArray objArray=new no_19_DuplicateElementInArray();
		objArray.method1();

	}

}
