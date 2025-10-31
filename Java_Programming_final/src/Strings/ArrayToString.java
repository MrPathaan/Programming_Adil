package Strings;

public class ArrayToString {
public static void main(String[] args) {
	char [] ch= {'T','R','A','I','N'};
	String str="";
	
	for(int i=0;i<ch.length;i++) {
		str=str+ch[i];
	}
	System.out.println(str);
}
}
