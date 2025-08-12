package RecursivaController;

public class Recursivaa {

	public Recursivaa() {
		 super();
		 }


public int Natural(int N) {
	//condiçao de parada
	if (N <= 0){
		return 0;
	} else {
		return N + Natural(N - 1);
		// retorna n + (n - 1)
	}
	
	}
}
	
