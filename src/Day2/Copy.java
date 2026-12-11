package Day2;
import java.util.Arrays;
public class Copy {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a= {10,20,30};
		int[] b=Arrays.copyOf(a, 5);
		System.out.println(Arrays.toString(b));
		
		//CopyOFRANGE  
		
		int[] c= {10,20,30,40,50};
		int[] d=Arrays.copyOfRange(c, 1,4);
		System.out.println(Arrays.toString(d));
	}
	

}
