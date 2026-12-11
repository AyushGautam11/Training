package Day1;
import java.util.Arrays;
public class Main {
	public static void main(String[] args) {
		int sum=0;
		int[] num= {10,20,30,40,50};
		int smallest=num[0];
		for(int i=0;i<num.length;i++) {
			if(smallest>num[i]) {
				smallest=num[i];
			}
		}
		System.out.println("Smallest is :  "+smallest);
	}
} 