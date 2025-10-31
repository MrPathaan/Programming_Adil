package day1Programming;

import java.util.Scanner;

public class ReverseNumber {
public static void main(String[] args) {
	//Scanner sc=new Scanner(System.in);
	//System.out.println("Enter a number");
	long number=123456789;
	long rev=0;
	while(number!=0) {
		long digit=number%10;
		rev=rev*10+digit;
		number=number/10;
	}
	System.out.println(rev);
}
}
