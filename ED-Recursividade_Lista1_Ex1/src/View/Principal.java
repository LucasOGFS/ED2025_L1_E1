package View;

import Controller.Recursiva;

public class Principal {
	
	public static void main(String[] args) {
		Recursiva rc = new Recursiva();
		
		int numero = 5;
		int soma = rc.SomaNaturais(numero);
		System.out.println(soma);
	}

}
