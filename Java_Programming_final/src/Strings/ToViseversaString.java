package Strings;

public class ToViseversaString {
public static void main(String[] args) {
	String str="adilZAMIR";
	String newStr="";
	String str1="";
	for(int i=0;i<str.length();i++) {
		char ch=str.charAt(i);
		if(ch>='A' && ch<='Z') {
			newStr=newStr+(char)(ch+32);
			}
		else {
			newStr=newStr+(char) (ch-32);
		}
	}
	System.out.println(newStr);
}
}
