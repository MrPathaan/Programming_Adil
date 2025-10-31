package Numbers;

public class SunnyNumber {
public static void main(String[] args) {
	int num=8;
	int next=num+1;
	int count=0;
	for(int i=1;i<num;i++) {
		
		if(i*i==next) {
			count++;
		}
		
	}
	if(count==1) {
		System.out.println("Sunny Number");
	}
	else {
		System.out.println("Nottt Sunny Number");

	}
	
}
}
