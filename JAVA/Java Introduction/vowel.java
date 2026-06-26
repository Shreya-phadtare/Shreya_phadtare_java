import java.util.*;
import java.io.*;
import java.lang.*;
class Vowel{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		System.out.print("enter a string");
		char ch=sc.next();
		switch(ch)
		{
			case 'a':
			case 'e':
			case 'i':
			case 'o':
			case 'u':
		System.out.print("it is a vowel");
		}
	}
}