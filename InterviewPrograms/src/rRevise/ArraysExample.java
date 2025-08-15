package rRevise;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;

public class ArraysExample {

	public static void main(String[] args) {
		Integer[] givenarr=  {65,11,120,10,3,41,0,11,32,96};
		System.out.println(Arrays.toString(givenarr));
		Arrays.sort(givenarr,Collections.reverseOrder());		
		System.out.println(Arrays.toString(givenarr));
	}

}
