import java.util.*;
import java.io.*;
import java.lang.*;
class Evenoddd{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
	System.out.print("enter a number");
	int i=sc.nextInt();
	 do{
		if(i%2==0){
			System.out.println(i+"number is even");
				}
		else{
			System.out.println(i+"number is odd");
		}
			i++;
	   } while(i<=10);
	}
}

