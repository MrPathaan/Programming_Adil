package JavaRecall;

class Alpha{
	void play() {
		System.out.println("I am Playing");
	}
}
class Beta extends Alpha{
	void read() {
		System.out.println(" I am Reading");
	}
}
public class Upcasting {
	public static void main(String[] args) {
		Alpha obj=new Beta();
		obj.play();
		//obj.read();
	}
	
}
