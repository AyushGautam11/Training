package Day2;
import java.util.Arrays;
public class Mismatch {

	public static void main(String[] args) {
		//NO difference
		int[] a= {10,20,30};
		int[] b= {10,20,30};
		System.out.println(Arrays.mismatch(a, b));
		
		//Difference at 2nd position
		int[] c= {10,99,30};
		int[] d= {10,20,30};
		System.out.println(Arrays.mismatch(c, d));
		
		//Difference at 1st position
		int[] e= {1,99,30};
		int[] f= {10,20,30};
		System.out.println(Arrays.mismatch(e, f));
		
		
		
		
	}

}
