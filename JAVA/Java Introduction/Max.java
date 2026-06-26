import java.util.*;
import java.io.*;
import java.lang.*;
class Max{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		System.out.print("enter a number");
		System.out.print("enter a first number");
		int a=sc.nextInt();
		System.out.print("enter a second number");
		int b=sc.nextInt();
		System.out.print("enter a third number");
		int c=sc.nextInt();
		if(a>b){
		if(a>c){
		System.out.print("a is maximum");
		}
		else{
		System.out.print("c is maximum");
		}
	}
	     else{
			if(b>a){
			System.out.print("b is maximum");
			}
			else{
			System.out.print("c is maximum");
			}
		}
	}
}


