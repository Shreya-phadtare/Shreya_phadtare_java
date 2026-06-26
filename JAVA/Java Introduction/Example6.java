class Generic<Shreya>{
	Shreya a;
	Shreya b;
	public Generic(Shreya a,Shreya b){
 		this.a=a;
		this.b=b;
}
}
class Example6{
	public static void main(String[] args){
		Generic<Integer> sc=new Generic(23,89);
		System.out.println(sc.a);
		System.out.println(sc.b);


		
     
}
}