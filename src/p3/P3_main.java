package h2;

public class H2_main {
	public static void main(String[] args) {
		int max = 10;
		int fix = 0;
		int wartend =6;
		boolean istVoll;
		
		int freiePlaetze = max - fix;
		
		if (freiePlaetze > 0 && wartend > 0) {
			int zuVergeben = Math.min(freiePlaetze, wartend);
			
			fix += zuVergeben;
			wartend -= zuVergeben;
		}
		istVoll = (fix >= max);
		
		System.out.println("Sitzplätze insgesammt: " + max);
        System.out.println("vergebene Sitzplätze: " + fix);
        System.out.println("Warteliste: " + wartend);
        System.out.println("Ist der Raum voll? " + istVoll);
	}

}
