package Numbers;

public class SwapValue {
public static void main(String[] args) {
	int a=10;
	int b=33;
//	int temp=a;  with 3rd variable;
//	a=b;
//	b=temp;
//	System.out.println(a+" "+b);
	
	// without 3rd variable
	a=a+b;
	b=a-b;
	a=a-b;
	System.out.println(a+" "+b);
}
}
