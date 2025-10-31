package day1Programming;


public class FibonaciSeries {
public static void main(String[] args) {
	int n1=0,n2=1;
	int end=6;
	
	for (int i=0;i<end;i++) {
		System.out.print(n1+" ");
		n2=n1+n2;
		n1=n2-n1;
		
	}
	System.out.print(n2+" ");

}
}
