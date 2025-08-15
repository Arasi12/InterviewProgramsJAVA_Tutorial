package interviewPrograms;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

public class ReverseAString {

	public void usingStringBuffer() {
		String givenString="Arasi";
		StringBuffer reverseBuffer=new StringBuffer();
		reverseBuffer.append(givenString);
		
		System.out.println(reverseBuffer.reverse());
	}
	
	public void usingCustomizedMethod() {
		String given="Mohan";
		char[] chararray=given.toCharArray();
		//System.out.println(chararray);
		String reverse="";
		
		for(int i=chararray.length-1;i>=0;i--) {
			reverse=reverse+chararray[i];	
			System.out.println(reverse);
		}
		
		System.out.println("Reverse String :"+reverse);
	}
	
	
	public void reverseusingcollection() {
		String given="Rakkimuthu";
		char[] myarray=given.toCharArray();
		
		List<Character> list=new ArrayList<Character>();
		
		for(Character character1 : myarray) {
			list.add(character1);
		}
		
		System.out.println(list);
		
		Collections.reverse(list);
		
		System.out.println(list);
		
		String finalString="";
		for(Character c: list) {
			finalString=finalString+c;
		}
		
		System.out.println(finalString);
		
	}
	
	public void name() {
		String given="Rakkimuthu";
		char[] myarray=given.toCharArray();
		
		String reverse="";
		  for(int i=0; i<myarray.length ; i++){
	            reverse =  myarray[i] + reverse;
	        }
	        System.out.println(reverse);
	}
	
	
	
	public static void main(String[] args) {
		ReverseAString reverseAString=new ReverseAString();
		System.out.println("--------------------------");
		System.out.println("Using StringBuffer");
		reverseAString.usingStringBuffer();
		System.out.println("--------------------------");
		System.out.println("Using Own logic - For loop");
		reverseAString.usingCustomizedMethod();
		System.out.println("--------------------------");
		System.out.println("Using Collection ArrayList");
		reverseAString.reverseusingcollection();
		
		System.out.println("\n--------------------------");
		reverseAString.name();
	}

}
