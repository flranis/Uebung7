package h2;

import java.util.Arrays;

public class H2_main {
	public static void main(String[] args) {

		int[] x = { 3, 2, 6, 4 };
		int[] y = { 3, 2, 6, 5 };
		int s = 4;
		int e = 4;

		System.out.println(Arrays.toString(change(x, y, s, e)));
	}

	public static int[] change(int[] a, int[] b, int start, int end) {
		if (end > start) {
			if (Arrays.compare(a, b) != 0) {
				int[] c = a;
				return c;
			}
			if (Arrays.compare(a, b) == 0) {
				Arrays.sort(a);
				int[] d = Arrays.copyOfRange(a, start, end);
				return d;
			}
		}
		return new int[0];

	}
}
