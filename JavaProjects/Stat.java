public class Stat {
	private int[] x;
	private int[] y;
	public Stat (int[] x, int[] y) {
		this.x = x;
		this.y = y;
	}
	public double sumOfResiduals(double slope) {
		double sum = 0;
		double observed;
		double expected;
		for (int i = 0; i < x.length; i++) {
			observed = y[i];
			expected = slope * x[i];
			sum += (observed - expected);
		}
		return sum;
	}
	public double findSlope(){
		double slope = 0.1;
		int counter = 0;
		while(sumOfResiduals(slope) <= sumOfResiduals(slope - 0.1)) {
			slope += 0.1;
			counter++;
		}
		return slope;
	}
	public static void main(String[] args) {
		int [] a = {1, 3, 4, 6, 7};
		int [] b = {3, 3, 5, 7, 9};
		Stat c = new Stat(a, b);
		System.out.print(c.findSlope());
	}
}
