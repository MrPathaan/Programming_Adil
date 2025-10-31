package day1Programming;

public class ArmstrongNumber {
public static void main(String[] args) {
	//153 → 1³ + 5³ + 3³ = 153 → Armstrong
	
	int num=153;
	int orgNum=num;
	int cube=0;
	while(num!=0) {
		int digit=num%10;
		cube=cube+(digit*digit*digit);
		num=num/10;
	}
	if(cube==orgNum) {
		System.out.println(" yes it is armstrong number");
	}
	else {
		System.out.println(" noooo ");
	}
}
}
