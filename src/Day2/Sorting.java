package Day2;
import java.util.Arrays;
public class Sorting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        int[] a={40,10,30,20};
        Arrays.sort(a);
        System.out.println(Arrays.toString(a));
        
        //SORT IN RANGE
        int[] b={50,40,10,30,20};
        Arrays.sort(b,1,4);
        System.out.println(Arrays.toString(b));
	}

}
