package interviewPrograms;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.TreeSet;

public class SmallestNumberInanArray {

	Integer givenarray[]= {9,8,4,7,2,64,8,54};

	public void findSmallest() {
		int smallest=Integer.MAX_VALUE;

		for(int i=0;i<givenarray.length;i++) {
			if(givenarray[i]<smallest) {
				smallest=givenarray[i];
			}
		}

		System.out.println("smallest "+smallest);
	}


	public void usingArray() {
		Arrays.sort(givenarray);
		System.out.println(givenarray[0]);
	}

	public void usingCollections() {
		List<Integer> myList=	Arrays.asList(givenarray);
		Collections.sort(myList);
		System.out.println(myList.get(0));	
	}

	public void usingTreeSet() {

		TreeSet<Integer> myTreeSet=new TreeSet<Integer>();
		for (Integer integer : givenarray) {
			myTreeSet.add(integer);
		}
		
		System.out.println(myTreeSet.first());
		
	}

	public static void main(String[] args) {

		SmallestNumberInanArray small=new SmallestNumberInanArray();
		//small.findSmallest();
		//small.usingArray();
		//small.usingCollections();
		small.usingTreeSet();
	}

}
