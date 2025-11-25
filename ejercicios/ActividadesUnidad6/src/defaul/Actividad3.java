package defaul;

import java.util.Scanner;

public class Actividad3 {

	public static void main(String[] args) {
		/*Introducir por teclado una frase palabra a palabra, y 
		mostrar la frase completa separando las palabras introducidas 
		con espacios en blanco. Terminar de leer la frase cuando alguna de las palabras 
		introducidas sea la cadena «fin» escrita con cualquier combinación de 
		mayúsculas/minúsculas. La cadena «fin» no aparecerá en la frase final.*/
		
		Scanner sc = new Scanner(System.in);
		String palabra = "";
		String compuesta = "";
		
		do {
		System.out.println("Introduce una palabra a añadir a la cadena, termina poniendo (fin)");
		palabra = sc.nextLine();
		if (!palabra.equalsIgnoreCase("fin")){
			compuesta = compuesta + palabra + " ";
		}
		}
		while (!palabra.equalsIgnoreCase("fin"));
		
		System.out.println(compuesta);
	}
}
