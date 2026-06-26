class Mithali{
	static void shreya(){
		System.out.println("first call");
		}
	static void Disha(){
			Mithali.shreya();
		System.out.println("second call");
		}
	static void Snehal(){
				Mithali.Disha();
		System.out.println("third call");
                 }
	
	}

class Fun{
	public static void main(String args[]){
		Mithali.shreya();
		Mithali.Disha();
		Mithali.Snehal();
		}
}
	
