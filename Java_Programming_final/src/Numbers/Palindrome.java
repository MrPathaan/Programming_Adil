package Numbers;

public class Palindrome {
public static void main(String[] args) {
	int num=1291;
	int temp=num;
	int rev=0;
	while(num>0) {
		int rem=num%10;
		rev=rev*10+rem;
		num=num/10;
	}
	if(rev==temp) {
		System.out.println(" Yes it is a Palindrome number ,"+rev);
	}
	else {
		System.out.println("No it is not a palindrome number");
	}
	
}
}
