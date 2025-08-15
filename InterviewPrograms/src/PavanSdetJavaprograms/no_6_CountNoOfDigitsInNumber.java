package PavanSdetJavaprograms;

public class no_6_CountNoOfDigitsInNumber {

	long given=659L;
	long given2=1000000000L;
	
	public void method1() {
		
	//	String givenString= Integer.toString(given);
		String givenString= ""+given;
		int count=0;
		
		for(int i=0;i<givenString.length();i++) {
			count++;
		}
		
		System.out.println(count);
		
	}
	
	
	
	public void method2() {
		int totalcount=0;
		while(given2>0) {
			given2=given2/10;
			totalcount++;
		}
		
		System.out.println(totalcount);
	}
	
	public static void main(String[] args) {
		no_6_CountNoOfDigitsInNumber count= new no_6_CountNoOfDigitsInNumber();
		count.method1();
		count.method2();

	}

}
