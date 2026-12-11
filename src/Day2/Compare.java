package Day2;
import java.util.Arrays;
public class Compare {

	public static void main(String[] args) {
		//Negative
		int[] a= {10,20};
		int[] b= {10,30};
		System.out.println(Arrays.compare(a, b));
		
		//Zero
		int[] c= {10,30};
		int[] d= {10,30};
		System.out.println(Arrays.compare(c, d));
		
		//Positive
		int[] e= {10,40};
		int[] f= {10,30};
		System.out.println(Arrays.compare(e, f));
		
		
		
	}

}
