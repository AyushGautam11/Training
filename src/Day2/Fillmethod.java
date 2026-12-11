package Day2;
import java.util.Arrays;
public class Fillmethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a=new int[4];
		Arrays.fill(a, 7);
		System.out.println(Arrays.toString(a));
		
		
		//FIll RANGE
		int[] b= {10,20,30,40,50};
		Arrays.fill(b,1,4,0);
		System.out.println(Arrays.toString(b));
		
		//SetAll Function
		int[] c=new int[5];
		Arrays.setAll(c,i->(i+1)*10);
		System.out.println(Arrays.toString(c));
		
		
		
		
		
		
		}

}
