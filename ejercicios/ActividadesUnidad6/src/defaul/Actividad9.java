package defaul;

import java.util.Scanner;

public class Actividad9 {

	public static void main(String[] args) {
		/*Los habitantes de Javalandia tienen un idioma algo extraño; 
		 * cuando hablan siempre comienzan sus frases con “Javalín, javalón”, 
		 * para después hacer una pausa más o menos larga (la pausa se representa 
		 * mediante espacios en blanco o tabuladores) y a continuación expresan el mensaje.
		 *  Existe un dialecto que no comienza sus frases con la muletilla anterior, 
		 *  pero siempre las terminan con un silencio, más o menos prolongado y 
		 *  la coletilla “javalén, len, len”. Se pide diseñar un traductor que,
		 *   en primer lugar, nos diga si la frase introducida está escrita en el 
		 *   idioma de Javalandia (en cualquiera de sus dialectos), y en caso afirmativo,
		 *    nos muestre solo el mensaje sin muletillas.
		 */
		//cadena.startsWith("hh") y endWith
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Dime una frase");
		String frase = sc.nextLine();
		String javalin1 = "Javalín, javalon";
		String javalin2 = "Javalén, len, len";
		
		if (frase.startsWith(javalin1) || frase.endsWith(javalin2)) {
			String translate = frase.replace(javalin1, "");
			String translateFinal = translate.replace(javalin2, "");
			System.out.println(translateFinal.trim());
			
		} else
			System.out.println("El texto no esta escrito en Javalés");
	}

}
