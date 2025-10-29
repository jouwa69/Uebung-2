package h3;

public class H3_main {
	public static void main(String[] args) {
		int i = 140, j = 150, k = 6;
		boolean Ausdruck1 = false;
		boolean Ausdruck2 = false;
		boolean Ausdruck3 = false;

		if (i > j) {
			Ausdruck1 = true;
		}
		if (i > 200) {
			Ausdruck2 = true;
		}
		if (j > 100) {
			Ausdruck3 = true;
		}

		k = -10;

		if (Ausdruck1 && !Ausdruck2 && !Ausdruck3) {
			k = 1;
		}
		if (Ausdruck1 && Ausdruck2 && !Ausdruck3) {
			k = 2;
		}
		if (Ausdruck1 && Ausdruck2 && Ausdruck3) {
			k = 3;
		}
		if (!Ausdruck1 && !Ausdruck2 && !Ausdruck3) {
			k = 4;
		}
		System.out.println("k = " + k);
	}
}
