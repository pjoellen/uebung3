package p1;

public class P1_main {
	public static void main(String[] args) {

		double guthaben = 0;
		double monEingang = 200;
		int rating = -2;
		boolean warnhinweis;
		boolean negativ;

		if (guthaben < 0) {
			negativ = true;
		} else {
			negativ = false;
		}

		if (guthaben > 0) {
			rating += 3;
		} else if (guthaben == 0) {
			rating += 2;
		} else {
			if (Math.abs(monEingang) >= Math.abs(guthaben)) {
				rating += 1;
			} else {
				rating -= 1;
			}
		}

		if (guthaben < 0 && Math.abs(monEingang) < Math.abs(guthaben) && rating < 0) {
			warnhinweis = true;
		} else {
			warnhinweis = false;
		}

		System.out.println("Bankkunden-Rating-System");
		System.out.println("Guthaben: " + guthaben);
		System.out.println("Monatlicher Eingang: " + monEingang);
		System.out.println("Negativ: " + negativ);
		System.out.println("Aktuelles Rating: " + rating);
		System.out.println("Warnhinweis: " + warnhinweis);

	}
}
