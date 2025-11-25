package defaul;

import java.util.Scanner;

public class Actividad4 {

	public static void main(String[] args) {
		/* Diseñar una aplicación que pida al usuario que introduzca una
		frase por teclado e indique cuántos espacios en blanco tiene.*/
		Scanner sc = new Scanner(System.in);
		int cont=0;
		System.out.println("Escribe una frase");
		String frase = sc.nextLine();
		
		for (int i=0; i<frase.length()-1;i++) {
			
			if (frase.charAt(i)== ' ') {
				cont++;
			}
		}
		System.out.println("Su frase tiene " + cont + " espacios en blanco");
	}

}
