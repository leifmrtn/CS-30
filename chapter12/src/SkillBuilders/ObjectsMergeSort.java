package SkillBuilders;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Scanner;

public class ObjectsMergeSort {
	
	public static void ObjectsMergeSort() {
		Scanner input = new Scanner(System.in);
		
		int numObjects;
		String[] test;
		String item;
		
		System.out.print("Enter number of objects: ");
		numObjects = input.nextInt();
		
		//Populate Array
		test = new String[numObjects];
		
		for(int i = 0; i < test.length; i++) {
			System.out.println("Enter a string: ");
			item = input.next();
			test[i] = item;
		}
		
		System.out.println("Unsorted: ");	
		displayArray(test);
		
		Sorts.mergeSort(test, 0, test.length -1);
		
		System.out.println("Sorted: ");
		displayArray(test);
		
	}
	
	public static void main(String[] array) {
		sortObjectArray();
	}
}
