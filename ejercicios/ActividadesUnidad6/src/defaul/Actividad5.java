package defaul;

import java.util.Scanner;

public class Actividad5 {

	public static void main(String[] args) {
		/* Pedir el nombre completo (nombre y apellidos) al usuario.
		El programa debe eliminar cualquier vocal del nombre. Por ejemplo, 
		“Álvaro Pérez” se mostrará “lvr Prz”. Solo se eliminan las vocales 
		(mayúsculas, minúsculas y acentuadas). El resto de caracteres no se modifican.*/
		
		Scanner sc = new Scanner(System.in);
		
		
		System.out.println(prueba2());
		
	}
	
public static void prueba1 () {
	
		Scanner sc = new Scanner(System.in);
		System.out.println("Dime el nombre completo a reducir");
		String name = sc.nextLine();
		
		String String1= name.replaceAll("a", "");
		String String2= String1.replaceAll("e", "");
		String String3= String2.replaceAll("i", "");
		String String4= String3.replaceAll("o", "");
		String String5= String4.replaceAll("u", "");
		String String6= String5.replaceAll("A", "");
		String String7= String6.replaceAll("E", "");
		String String8= String7.replaceAll("I", "");
		String String9= String8.replaceAll("O", "");
		String String10= String9.replaceAll("U", "");
		String String11= String10.replaceAll("Á", "");
		String String12= String11.replaceAll("É", "");
		String String13= String12.replaceAll("Í", "");
		String String14= String13.replaceAll("Ó", "");
		String String15= String14.replaceAll("Ú", "");
		String String16= String15.replaceAll("á", "");
		String String17= String16.replaceAll("é", "");
		String String18= String17.replaceAll("í", "");
		String String19= String18.replaceAll("ó", "");
		String String20= String19.replaceAll("ú", "");
		
		
		
		System.out.println(String20);
		
	
}

public static String prueba2 () {
	
	String VOCALES ="aeiouáéíóúAEIOUÁÉÍÓÚ";
	Scanner sc = new Scanner(System.in);
	System.out.println("Dime el nombre completo a reducir");
	String name = sc.nextLine();
	
	
//RECORRE CARACTER A CARACTER
	/*StringBuilder sb = new StringBuilder();
	for (int i=0; i<name.length(); i++) {
		char caracter = name.charAt(i);
	}*/
	
	//o
	StringBuilder sb = new StringBuilder();
	for (char caracter : name.toCharArray()) {
		if (VOCALES.contains(Character.toString(caracter))) {
			sb.append((""));
			
		} else {
			sb.append(caracter);
		}
	}
return sb.toString();
}
	
	
}
