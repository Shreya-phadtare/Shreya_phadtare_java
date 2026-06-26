import java.util.*;
import java.io.*;
import java.lang.*;
class Example2{
	public static void main(String args[])throws IOException{
	BufferedReader sc=new BufferedReader(new InputStreamReader(System.in));
	System.out.print("Enter name");
	String name=sc.readLine();
	System.out.print("Enter number");
	String number=sc.readLine();
	System.out.print("enter email");
	String email=sc.readLine();
	System.out.println("name" +name);
	System.out.println("number" +number);
	System.out.println("email" +email);
	}
}