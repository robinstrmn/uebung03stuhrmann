package h1;

public class h1_Main {

	public static void main(String[] args) {
		double monEingang = 6;
		double guthaben = -5;
		int rating = -4;
		boolean Warnhinweis;
		boolean negativ = true;
		double monEingangbetrag;
				if (guthaben<0) {
					negativ = true;
					
					
					
					if (monEingang<-guthaben) {
						rating = rating - 1;
						if (rating<0) {
							Warnhinweis = true;
						} 
					}
					else {
						rating = rating + 1;
				}
				}
				else{ 
					if (guthaben>0) {
				
					negativ = false;
					rating = rating +3;
					}
					else {
						negativ = false;
						rating = rating +2;
					}
				}

System.out.println("Die Kundin hat das rating " + rating + ", das Guthaben " + guthaben + "und einen monatlichen eingang von " + monEingang);
	}

}
