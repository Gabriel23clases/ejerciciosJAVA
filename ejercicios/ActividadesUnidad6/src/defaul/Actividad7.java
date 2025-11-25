package defaul;
import java.util.Scanner;
public class Actividad7 {

	public static void main(String[] args) {
		/*Diseñar un programa que solicite al usuario una frase y una palabra. 
		 A continuación buscará cuántas veces aparece la palabra en la frase.
		 */
		Scanner sc = new Scanner(System.in);
		System.out.println("Dime una frase");
		String frase = sc.nextLine();
		System.out.println("Dime una palabra");
		String palabra = sc.nextLine();
		
		// cont es acumulador y cont2 contador
		int cont= 0, cont2=0; int index;
		
		do{
			
		index = frase.indexOf(palabra, cont);
		
		if (index != -1) {
			
			cont= index +1;
			cont2++;
		}
		
		else {
			break;
		}
		
		}
		while (index != -1);
		
		System.out.println("la palabra se repite " + cont2 + " veces");
	}

}
