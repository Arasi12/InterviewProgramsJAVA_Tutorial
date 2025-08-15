package rRevise;

import java.util.Arrays;
import java.util.Collections;
import java.util.function.IntPredicate;

public class STringOperations {

	public static void main(String[] args) {
	
		String string1= "mohanarasi";
		String string2= "arasimohan";
		
		char[] charar1=string1.toCharArray();
		char[] chararr2=string2.toCharArray();
		System.out.println(charar1.length);
		//Collections.sort(charar1, Collections.reverseOrder());
		Arrays.sort(chararr2);
		
		boolean equality=Arrays.equals(charar1, chararr2);
		
		if(equality==true) {
			System.out.println("Two strings are Anagrams");
		}else {
			System.out.println("Two strings are not Anagrams");
		}
		
		
	}
	
}
