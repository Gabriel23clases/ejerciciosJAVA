package defaul;
import java.util.Scanner;
public class Actividad13 {

	public static void main(String[] args) {
		/*Diseñar un algoritmo que lea del teclado una frase e indique, para la letras que
		 *  aparecen en la frase, cuántas veces se repite cada una.
		 *   Se consideran iguales las letras mayúsculas y las minúsculas
		 *    para realizar la cuenta. Un ejemplo sería:

Frase : En un lugar de la Mancha .
Resultado :
a : 4 veces
d : 1 vez
e : 2 veces
. . .*/
		Scanner sc = new Scanner(System.in);
		System.out.println("Dime una frase");
		String frase = sc.nextLine();
		frase.toLowerCase();
		
		for (int i=0; i< frase.length(); i++) {
			
			char caracter = frase.charAt(i);
			int cont=0;
			
			for (int j=0; j<frase.length(); j++) {
				char caracter2 = frase.charAt(j);
				if (caracter== ' ') {
					break;
				}
				if (caracter==caracter2) {
					cont++;
				}
	
			}
			
					
			if (caracter!= ' ') {
	
			System.out.println(caracter + " aparece " + cont + " numero de veces");
			}
				}
			
			}
		
		
	}
	
	
	


