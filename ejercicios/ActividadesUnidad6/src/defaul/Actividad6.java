package defaul;

public class Actividad6 {

	public static void main(String[] args) {
		/* Diseñar una función a la que se le pase una cadena de caracteres 
		y la devuelva invertida. Un ejemplo, la cadena “Hola mundo” quedaría “odnum aloH”*/
		
		String cadena = "Aloh Presidente";
		
		/*for (int i=cadena.length()-1; i>=0; i--) {
			System.out.print(cadena.charAt (i));
			*/
		System.out.println(cadenainversa(cadena));
		
		}
		
	
	public static String cadenainversa (String cadena) {
		StringBuilder sb = new StringBuilder();
		for (int i=cadena.length()-1; i>=0; i--) {
			sb.append(cadena.charAt(i));
		}
		return sb.toString();
		
		
	}
}
