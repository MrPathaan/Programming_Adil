package day2Programming;

public class PrimeNumber {
public static void main(String[] args) {
	int num=18;
	
	
	for(int i=2;i<num;i++) {
		int temp=0;
		for(int j=2;j<i;j++) {
		if(i%j==0) {
//			
			temp=1;
			break;
		}
	
		}
		
		if(temp==0) {
			System.out.print(i+" ");
		}
	}
	
	
	
	
//	if(temp==1) {
//		System.out.println(" the given number is not prime");
//	}
//	else {
//		System.out.println(" the given number is  prime");
//		
//	}
}
}
