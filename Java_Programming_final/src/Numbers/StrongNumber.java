package Numbers;

public class StrongNumber {
public static void main(String[] args) {
	int num=145;int temp=num;
	int sum=0;
	while(num>0) {
		int prod=1;
		int rem=num%10;
		for(int i=1;i<=rem;i++) {
			prod=prod*i;
		}
		
		sum=sum+prod;
		num=num/10;
		
	}
	if(temp==sum) {
		System.out.println(" Strong number");
	}
	else {
	System.out.println("Not Strong number");
	}

}
}
