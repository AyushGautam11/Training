package Day2;
import java.util.Arrays;
public class DeeptoString {

	public static void main(String[] args) {
		
		//DEEP STRING
		int[][] a= {{1,2},{3,4}};
		System.out.println(Arrays.deepToString(a));
		
		//DEEP EQUALS
		int[][] c= {{1,2},{3,4}};
		int[][] b= {{1,2},{3,4}};
		System.out.println(Arrays.deepEquals(c,b));
		
		
		//STREAM SUM
		int[] e= {10,20,30,40};
		int sum=Arrays.stream(e).sum();
		System.out.println(sum);
		
		
		
		//MIN MAX AVG 
		int[] f= {10,20,30,40};
		int min=Arrays.stream(f).min().orElse(0);
		System.out.println(min);
		int max=Arrays.stream(f).max().orElse(0);
		System.out.println(max);
		double avg=Arrays.stream(f).average().orElse(0);
		System.out.println(avg);
		
		
		
		//FILTER COUNT
		int[] g= {1,2,3,4,5,6};
		int[] even=Arrays.stream(g).filter(x->x%2==0).toArray();
		System.out.println(Arrays.toString(even));

		int[] h= {5,10,15,20,25};
		long eve=Arrays.stream(h).filter(x->x%2==0).count();
		System.out.println(eve);
		
		
		
		
		
		
		
		
	}

}
