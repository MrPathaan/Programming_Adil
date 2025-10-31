package day1Programming;

public class FibonaciNthnumber {
public static void main(String[] args) {
	int n1=0;
	int n2=1;
	int temp=0;
	int target=6;
	for (int i = 1; i <target ; i++) {
		temp=n1+n2;
		 n1=n2;
		 n2=temp;
		 
		 
	}
	System.out.print(n1);
}
}
