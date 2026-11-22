package javaclasstheory;
import java.util.*;
import java.util.Scanner;

public class eh {
//	public static void hi() {
//		System.out.println("hi");
//		hi();
//	}
	
	//throws exception to calling method
	public static void hello() throws Exception{
		System.out.println(10/0);
	}

	public static void main(String[] args) {
		
		//arithmetic exception
//		System.out.println("Program Start");
//		int a = 10;
//		int b = 0;
//		try {
//			System.out.println(a/b);
//		}
//		catch (ArithmeticException ae) {
//			System.out.println(ae);
//		}
//		System.out.println("Program End");
//		
		//input mismatch exception
//		Scanner s = new Scanner(System.in);
//		System.out.println("Enter the Data");
//		try {
//			int a = s.nextInt();
//			System.out.println(a);
//		}
//		catch (InputMismatchException ime) {
//			System.out.println("String or Sentence only to be allowed");
//		}
		
		//negative index array size
//		try {
//			int a[] = new int[-52];
//		}
//		catch (NegativeArraySizeException e) {
//			System.out.println("Only positive integer size to be allowed");
//		}
		
		//stack overflow memory
//		try {
//			hi();
//		}
//		catch (StackOverflowError e) {
//			System.out.println("Stack memory is in overflow");
//		}
		
		//stack overflow error
//		try {
//			int size = Integer.MAX_VALUE;
//			int a[] = new int[size];
//		}
//		catch(OutOfMemoryError of) {
//			System.out.println("Size Exceeds the limit");
//		}
		
		//throw -> Manual error raising
//		try {
//			System.out.println(10/0);
//		}
//		catch (Exception e) {
//			System.err.println("the number is not divided by zero");
//			throw new InputMismatchException("hi");
//		}
//		finally {
//			System.out.println("hi im finally");
//		}
		
		try {
			hello();
		} catch (Exception e) {
			System.out.println("error");
		}


	}

}
