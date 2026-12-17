package SkillBuilders;

import java.util.ArrayList;
import java.util.Random;

public class ArrayListSort {
	
	public static void displayArray(ArrayList<Double> array) {
		for(Double num: array) {
			System.out.println(num);
		}
	}
	
	public static void ArrayListSort() {
		final int NUMOBJECTS = 10;
		
		ArrayList<Double> doubleArray = new ArrayList<Double>();
		
		//Populate the Array List
		for(int i = 0; i < NUMOBJECTS; i++) {	
			doubleArray.add(new Double(Math.random()));
		}
		System.out.println("Unsorted: ");
		displayArray(doubleArray);
		
		Sorts.selectionSort(doubleArray);
		
		System.out.println("Sorted: ");
		displayArray(doubleArray);
		
	}
	
	public static void main(String[] args) {
		ArrayListSort();

	}

}
