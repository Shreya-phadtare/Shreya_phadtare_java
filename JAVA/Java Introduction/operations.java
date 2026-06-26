import java.util.*;
import java.io.*;
import java.lang.*;
class Operations{
		public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		System.out.print("ENTER A STRING");
		String str1="HelloWorld";
		String str2="shreyaphadtare";
		System.out.println("length of str1:"+ str1.length());
		System.out.println("char at index:"+ str1.charAt(0));
		System.out.println("substring of string:"+ str1.substring(4));
		System.out.println("substring of start and end:"+ str1.substring(2,5));
		System.out.println("index of 'o' in str1:"+ str1.indexOf('o'));
		System.out.println("uppercase str1:"+ str1.toUpperCase());
		System.out.println("lowercase str1:"+ str1.toLowerCase());
		System.out.println("trimed str2:"+ str2.trim());
		System.out.println("replaced 'o' with 'a' in str1:"+ str1.replace('o','a'));
		System.out.println("str1 equals str2:"+ str1.equals(str2));
	}
}
		

		
		
		
		
		
		
		