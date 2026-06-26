import java.util.*;
import java.io.*;
import java.lang.*;
class Evenodd{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
	System.out.print("enter a number");
	int i=sc.nextInt();
	while(i<=10){
		if(i%2==0){
			System.out.println(i+"number is even");
				}
		else{
			System.out.println(i+"number is odd");
		}
			i++;
	}
}
}
			

	
			