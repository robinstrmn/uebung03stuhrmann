package h3;

public class h3_Main {

	public static void main(String[] args) {
		int max = 100;
		int fix = 20;
		int wartend = 35;
		boolean istVoll = true;
		if (max == fix) {
			istVoll = true;
			
		}
		else {
			istVoll = false;
			
		}
			
		
		while(max>fix) {
			if (wartend > 0){
				wartend = wartend  -1;
				fix = fix +1;
			}
			else {
				break;
			}
		}
		
		System.out.println(max + " " + fix + " " + wartend);


	}

}
