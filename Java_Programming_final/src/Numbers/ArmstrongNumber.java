package Numbers;

public class ArmstrongNumber {
public static void main(String[] args) {
	int num=153;
	int temp=num;
	int qube=1;
	int sum=0;
	while(num>0){
		int rem=num%10;
		qube=rem*rem*rem;
		sum=sum+qube;
		num=num/10;
		System.out.println(qube);
	}
	if(sum==temp) {
		System.out.println("it is a ArmStrong number");
	}
	else {
		System.out.println("it is not a armstrong number");
	}
	
}
}
