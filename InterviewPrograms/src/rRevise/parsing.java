package rRevise;

import java.util.Iterator;

public class parsing {

	public static boolean isPangram(String teststr) {
		String pangchararr="abcdefghijklmnopqrstuvwxyz";
		teststr=teststr.toLowerCase(); 
		
		if(teststr.length()<26) {
			return false;
		}else {
		boolean flag=false;
			
			for (int i=0;i<teststr.length();i++) {
				for (int j=0;j<pangchararr.length();j++) {
					if(teststr.contains(String.valueOf(pangchararr.charAt(j)))) {
						flag=true;
					}else {
						flag=false;
					}
				}
			}
			
			
			return flag;
		}
		
		
		
	}
	
	public static void main(String[] args) {
		
		String testString1 = "The quick brown fox jumps over the lazy dog"; // A pangram
        String testString2 = "Hello World"; // Not a pangram
        String testString3 = "abcdefghijklmnopqrstuvwxyz"; // A pangram
        
        System.out.println(testString1+ " : "+isPangram(testString1));
        System.out.println(testString2+ " : "+isPangram(testString2));
        System.out.println(testString3+ " : "+isPangram(testString3));
	}

}
