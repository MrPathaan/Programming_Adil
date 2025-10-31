package day2Programming;

import java.util.Iterator;

public class ReverseString {
public static void main(String[] args) {
	String city="KOLKATA";
	String rev="";
	for(int i=city.length()-1;i>=0;i--) {
		rev=rev+city.charAt(i);
	}
	System.out.println(rev);
	//System.out.println(city);
}
}
