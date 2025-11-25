package defaul;

import java.util.Scanner;

public class Actividad10 {

	public static void main(String[] args) {
		/*Disponemos de la siguiente relación de letras:

1
conjunto 1: e i k m p q r s t u v
conjunto 2: p v i u m t e r k q s

mediante la cual es posible codificar un texto, convirtiendo cada letra del conjunto 1,
 en su correspondiente del conjunto 2. El resto de las letras no se modifican. 
 Los conjuntos se utilizan tanto para codificar mayúsculas como minúsculas, 
 mostrando siempre la codificación en minúsculas.

Un ejemplo: la palabra «PaquiTo» se codifica como «matqvko».

Se pide realizar un programa codificador, en el que se implemente la función,
char codifica(char conjunto1[],char conjunto2[], char c)
que devuelve el carácter c codificado según los conjuntos 1 y 2 que se le pasan.*/
Scanner sc = new Scanner(System.in);
	String conjunto1 = ("eikmpqrstuv");
	String conjunto2 = ("pviumterkqs");
	String frase = ("Ey que tal");
	StringBuilder cadenaCodificada = new StringBuilder();
	for (int i =0; i<frase.length(); i++) {
		char c_actual = frase.charAt(i);
		char codificado = codifica (conjunto1.toCharArray(), conjunto2.toCharArray(), c_actual );
			cadenaCodificada.append(codificado);
			
		}
	System.out.println(cadenaCodificada);
	
	}
	public static char codifica (char conjunto1[], char conjunto2[], char c ) {
		c = Character.toLowerCase(c);
		for (int i =0; i<conjunto1.length; i++) {
			if (conjunto1[i] == c) {
				return conjunto2 [i];
			}
		
		}
		return c;
		
	}

}
