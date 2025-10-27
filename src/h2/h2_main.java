package h2;

public class h2_main {

	public static void main(String[] args) {
		int i=55,j=42,k=4;
		int min, max;
		
		// Minimum bestimmen
		if (i<j&&i<k) {
			min=j;
		} else if (j<i&&j<k ) {
			min=j;
		} else {
			min=k;
		}
		// Maximum bestimmen
		if (i>j&&i>k) {
			max=i;
		} else if (j>i&&j>k) {
			max=j;
		} else {
			max=k;
		}
		System.out.println("Minimum:"+min);
		System.out.println("Maximum:"+max);

	}

}
