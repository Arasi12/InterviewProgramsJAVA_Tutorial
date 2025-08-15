package interviewPrograms;

public class SwapTwoNumbers {

	public void usingThirdVariable() {
		int mysalary=20000;
		int superiorsalary=50000;
		int temp;
		
		temp=mysalary;
		mysalary=superiorsalary;
		superiorsalary=temp;
		
		System.out.println(mysalary+" :MySal");
		System.out.println(superiorsalary+ " :SuperiorSalary");		
	}
	
	
	public void withoutThirdvariable() {
		/*
		 * a=a-b
		 * b=a+b
		 * a=b-a
		 */
		
		
		int first=20;
		int second=50;
		
		first=first-second;
		second=first+second;
		first=second-first;
		System.out.println(first);
		System.out.println(second);
		
	}
	
	public static void main(String[] args) {
		SwapTwoNumbers swap=new SwapTwoNumbers();
		swap.usingThirdVariable();
		swap.withoutThirdvariable();
	}

}
