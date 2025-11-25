package defaul;

import java.util.Scanner;

public class Actividad1 {

	public static void main(String[] args) {
		/*Introducir por teclado dos palabras e indicar cuál de ellas es la más 
		corta, es decir, la que contiene menos caracteres.*/
		Scanner sc = new Scanner(System.in);
		System.out.println("Introduce la primera palabra");
		String palabra1 = sc.nextLine();
		System.out.println("Introduce la segunda palabra");
		String palabra2 = sc.nextLine();
		if (palabra1.length () > palabra2.length()) {
			System.out.println("La segunda palabra es mas corta");
		}else 
			if (palabra1.length () == palabra1.length()) {
				System.out.println("Tienen los mismos caractéres");
			}
				System.out.println("La primera palabra es más corta");
		}
	}


