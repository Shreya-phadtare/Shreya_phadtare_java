import java.util.*;
import java.io.*;
import java.lang.*;
class Even{
	static void display(){
		Scanner sc=new Scanner(System.in);
		System.out.print("enter a number");
		int a=sc.nextInt();
		if(a%2==0){
			System.out.println("number is even");
		}
		else{
			System.out.println("number is odd");
		}
		
	}
}
 class Number{
		public static void main(String[] args){
			Even.display();
	}
}
		