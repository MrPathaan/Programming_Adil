package day1Programming;

public class PalindromeNumber {
public static void main(String[] args) {
	int num=121; 
	int orginalNum=num;
	int temp=0; 
	while( num!=0){ 
		int digit=num%10; 
		temp=temp*10+digit;
		num=num/10;
		}
	if(temp==orginalNum){
		System.out.println(" it is a palindrome number");
	}
	else {
		System.out.println(" it is not a palindrome number");

	}
}
}
