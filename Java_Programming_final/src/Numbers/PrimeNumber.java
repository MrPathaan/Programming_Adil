package Numbers;

public class PrimeNumber {
public static void main(String[] args) {
	int num=17;
	int temp=0;
	for(int i=2;i<num;i++) {
		if(num%i==0) {
			temp=1;
		}
	}
if(temp==1) {
	System.out.println(" it is not a prime number");
}
else {
	System.out.println("it is a prime number");
}
}
}
