package Strings;

public class countStringCharacter {
public static void main(String[] args) {
	String str="LocoPilot4286";
	int count=0;
	int sum=0;
	for(int i=0;i<str.length();i++) {
		char ch=str.charAt(i);
		if(ch>='0' && ch<='9') {
			
			count++;
			sum=sum+(ch-'0');
			
		}
	}
	System.out.println(count);
	System.out.println(sum);
	
}
}
