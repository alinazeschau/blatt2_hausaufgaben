package h3;

public class h3_main {

	public static void main(String[] args) {
		int i=204;
		int j=110;
		int k=-10; // Startwert
		// Ausdruck 1:i>j
		// Ausdruch 2:i>200
		// Ausdruck 3:j>100
		if (i>j) {
			if (!(i>200)&&!(j>100)) {
				k=1;
			} else if (i>200&&!(j>100)) {
				k=2;
			} else if (i>200&&j>100) {
				k=3;
			}
		}  else if (!(i>j)&&!(i>200)&&!(j>100)) {
			k=4;
		}
		System.out.println("Werte von k:"+k);

	}

}
