package interviewPrograms;
public class ReverseWordsInaSentence {

	public static void main(String[] args) {
		
		String given= "I Love India India is my country";
		
		String reversed="";
		
		String[] temp=given.split(" ");
		
		//System.out.println(temp[1]);
		
		
		for(int i=temp.length-1;i>=0;i--) {
			//System.out.print(temp[i]+" ");
			reversed=reversed+temp[i]+" ";
		}
		
		
		System.out.println("Reversed : "+reversed);
	}

}
