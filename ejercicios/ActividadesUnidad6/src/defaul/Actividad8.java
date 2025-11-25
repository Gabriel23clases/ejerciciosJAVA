package defaul;

import java.util.Scanner;

public class Actividad8 {

	public static void main(String[] args) {
		/* Realizar un programa que lea una frase del teclado y nos indique si es palíndroma, 
		 * es decir, que la frase sea igual leyendo de izquierda a derecha,
		 *  que de derecha a izquierda, sin tener en cuenta los espacios. 
		 *  Un ejemplo de frase palíndroma es: Dábale arroz a la zorra el abad.
		 *  Las vocales con tilde hacen que un algoritmo tome una frase palíndroma como si 
		 *  no lo fuese. Por esto, supondremos que el usuario introduce la frase sin tildes.

		 */

			Scanner sc = new Scanner(System.in);
			System.out.println("Escribe una frase sin tildes");
			String frase = sc.nextLine();
			String Espacio = " ";
			
			//Quitar espacios a la frase
			
			StringBuilder sb = new StringBuilder();
			for (char caracter : frase.toCharArray()) {
				if (Espacio.contains(Character.toString(caracter))) {
					sb.append((""));
				} else {
					sb.append(caracter);
						}
					
}		
			//Variable junto que almacene la palabra sin espacios
			String junto = sb.toString();
			
			
				StringBuilder nb = new StringBuilder();
				for (int i=junto.length()-1; i>=0; i--) {
					nb.append(junto.charAt(i));
				}
		        //variable reves que almacene la palabra al reves
				String reves = nb.toString();
				//Comparamos si son iguales
				
				System.out.println(junto);
				
				System.out.println(reves);
				
				//Comparamos
				if (junto.equalsIgnoreCase(reves)) {
					System.out.println("Son palindromas");
				} else
					System.out.println("No son palindromas");
}
}
