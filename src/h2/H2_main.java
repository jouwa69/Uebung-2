package h2;

public class H2_main {
	public static void main(String[] args) {
		int i = 10111, j = 20, k = 111, min = 0, max = 0;
		if (i > j && i > k) {
			max = i;
		}
		if (j > i && j > k) {
			max = j;
		}
		if (k > i && k > j) {
			max = k;
		}
		if (i < j && i < k) {
			min = i;
		}
		if (j < i && j < k) {
			min = j;
		}
		if (k < i && k < j) {
			min = k;
		}
		System.out.println ("min = " + min + " and max = " + max);
	}
}
