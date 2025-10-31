package day1Programming;

public class PrimeNumberInRange {
public static void main(String[] args) {
	int start=2;
	int end=17;
	for(int i=start;i<=end;i++) {
		int count=0;
		for(int j=1;j<=i;j++) {
			if(i%j==0) {
				count++;
			}
			
		}
		if(count==2) {
			System.out.println(i);
		
		}
	}
}
}
