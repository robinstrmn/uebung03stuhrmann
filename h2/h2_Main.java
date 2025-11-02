package h2;

public class h2_Main {

	public static void main(String[] args) {
		int jahr = 400;
		boolean schalt = false;
		if (jahr % 4 == 0) {
			if (jahr % 100 == 0) {
				if(jahr % 400 == 0) {
					schalt = true;
				}
				else {
					schalt = false;
			
				}
			}
			else {
				schalt = true;
			}
				
		}
		else {
			schalt = false;
		}
		if (schalt == true) {
			System.out.println("Das Jahr " + jahr + " ist ein Schaltjahr");
			
		}
		else {
			System.out.println("Das Jahr " + jahr + " ist kein Schaltjahr");
			
		}
		
	}

}
