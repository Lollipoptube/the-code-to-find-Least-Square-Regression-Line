public class main {
    public static void main(String[] args) {
		int [] a = {1, 3, 4, 6, 7};
		int [] b = {3, 3, 5, 7, 9};
		Stat c = new Stat(a, b);
		System.out.print(c.findSlope());
	}
}