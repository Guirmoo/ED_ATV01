package View;

import RecursivaController.Recursivaa;

public class mestre {
	

	public static void main(String[] args) {
		Recursivaa rc = new Recursivaa();
		 int N = 9;
		
		int soma = rc.Natural(N);
		
		 System.out.println("soma deles ==> "+soma);
		 
	}
}
