package day2Programming;

public class SwapNumberWithoutAdding {
public static void main(String[] args) {
	int a=17;
	int b=66;
	
//	a=a*b;
//	b=b/a;
//	a=b/a;
	a=a*b;
	b=a/b;
	a=a/b;
	System.out.println(a+" "+b);
}
}
