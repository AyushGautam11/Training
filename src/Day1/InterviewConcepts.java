package Day1;

import java.util.Arrays;

public class InterviewConcepts {

	public static void main(String[] args) {
		int[] a= {100,20,30};
		int[] b=a;
		a[0]=100;
		System.out.println(Arrays.toString(a));
		System.out.println(Arrays.toString(b));

	}

}
