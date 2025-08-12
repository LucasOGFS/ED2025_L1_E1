package Controller;

public class Recursiva {
	
	public Recursiva(){
		super();
	}
	
	public int SomaNaturais(int valor) {
		// Quando o valor for menor ou igual a 0
		if(valor <= 0) {
			return 0;
		}
		else {
			return valor + SomaNaturais(valor - 1);
			// O retorno é obtido pelo valor de n + (n - 1)
		}
	}
}
