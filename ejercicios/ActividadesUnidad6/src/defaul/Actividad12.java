package defaul;

import java.util.Scanner;

public class Actividad12 {

	public static void main(String[] args) {
		/*Un anagrama es un palabra, o frase, que resulta de la transposición de 
		 * otra palabra o frase. Ejemplos de anagramas para la palabra roma son: 
		 * amor, ramo o mora. Construir un programa que solicite al usuario dos palabras
		 *  e indique si son anagramas una de otra.*/
		Scanner sc = new Scanner(System.in);
		System.out.println("Dime una palabra");
		String frase1 = sc.nextLine();
		System.out.println("Dime otra palabra");
		String frase2 = sc.nextLine();
		frase1.toLowerCase();
		frase2.toLowerCase();
		int cont=0;
		if (frase1.length() == frase2.length()) {
			for (int i= 0; i<frase1.length(); i++) {
				//anag es la variable que almacena cada caracter de la palabra 1
				char anag = frase1.charAt(i);
				for (int j=0; j<frase2.length(); j++) {
					char anag2 = frase2.charAt(j);
					if (anag2 == anag) {
						cont++;
						break;
					}
				}
			}
		} 
		if (cont==frase1.length()) {
			System.out.println("Es un anagrama");
		} else {
			System.out.println("No es un anagrama");
		}
		
	}

}
