package defaul;

import java.util.Scanner;

public class Actividad2 {
	static Scanner sc = new Scanner(System.in);
	public static void main(String[] args) {
		
		/*Diseñar el juego acierta la contraseña. 
		La mecánica del juego es la siguiente: el primer jugador introduce 
		la contraseña; a continuación, el segundo jugador debe teclear palabras 
		hasta que la acierte. Realizar dos versiones; en la primera las únicas 
		pistas que se proporcionan son el número de caracteres y cuáles son 
		el primer y el último carácter de la contraseña. En la segunda versión 
		se facilita el juego indicando si la palabra introducida es mayor
		o menor, alfabéticamente, que la contraseña.*/
		
		System.out.println("¿Quiere jugar en normal (1) o fácil (2)?");
		int dif = sc.nextInt();
		
		switch (dif) {
		case 1:
			primeraVersion();
			break;
		case 2:
			segundaversion();
		default: System.out.println("Solo 1 o 2");
			break;
		}
		
		
	
	}
	
	public static void primeraVersion() {
		System.out.println("Jugador 1, introduzca la contraseña a adivinar:");
		String contra = sc.nextLine();
		contra = sc.nextLine();
		
			String resp="";
			do {
				System.out.println("Jugador 2, adivina la contraseña sabiendo que");
				System.out.println("la contraseña tiene " + contra.length() + " caractéres");
				System.out.println("La primera letra es " + contra.charAt(0));
				System.out.println("La última letra es " + contra.charAt(contra.length()-1));
				resp= sc.nextLine();
			}
			
			while ( !contra.equals(resp));
		
		
		

	
	System.out.println("Acertaste");
	
	}
	public static void segundaversion () {
		System.out.println("Jugador 1, introduzca la contraseña a adivinar:");
		
		String contra = sc.nextLine();
		contra = sc.nextLine();
		System.out.println("la contraseña tiene " + contra.length() + " caractéres");
		System.out.println("La primera letra es " + contra.charAt(0));
		System.out.println("La última letra es " + contra.charAt(contra.length()-1));
		
		String resp="";
		do {
			System.out.println("Jugador 2, adivina la contraseña:");
			
			resp= sc.nextLine();
			if (contra.length()> resp.length()) {
				System.out.println("Su palabra es demasiado pequeña");
			}else
				if (contra.length()== resp.length()) {
					System.out.println("La palabra tiene el mísmo número de caractéres que la contraseña");
				} else
					System.out.println("Su palabra es demasiado grande");
		}
		
		while ( !contra.equals(resp));
	
	
	


			System.out.println("Acertaste");


		
		
		
		
	}

}
