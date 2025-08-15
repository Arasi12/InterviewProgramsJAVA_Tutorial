package rRevise;

public class Swap2Numbers {

	public void Swap2Numbers() {
		int a=10;
		int b=23;
		
		a=a-b;
		b=a+b;
		a=b-a;
				
		System.out.println("A: "+a+ " B: "+b);
	}
	
	public static void main(String[] args) {
		Swap2Numbers obj=new Swap2Numbers();
		obj.Swap2Numbers();
	}

}
