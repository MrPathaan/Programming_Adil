package day1Programming;

public class SumOfDigitOfNumber {
public static void main(String[] args) {
	int num=95643;
	int sum=0;
	while(num !=0) {
		int digit=num%10;
		sum=sum+digit;
		num=num/10;
	}
	
	System.out.println(sum);
}
}
