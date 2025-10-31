package Numbers;

public class FindNoOfDigit {
public static void main(String[] args) {
	int num=4562276;
	int temp=0;
	while(num>0) {
		temp++;
		num=num/10;
	}
	System.out.println(temp);
	
}
}
