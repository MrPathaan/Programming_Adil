package Numbers;
//spy number means if the product and sum of number's digit is same like 123;
public class SpyNumber {
public static void main(String[] args) {
	int num=123;
	
	int sum=0;
	int prod=1;
	while(num>0) {
		int rem=num%10;
		sum=sum+rem;
		prod=prod*rem;
		num=num/10;
		
	}
	if(sum==prod) {
		System.out.println(" yes it is SPY number");
	}
	else {
		System.out.println(" no it is not a SPY number");
	}
}
}
