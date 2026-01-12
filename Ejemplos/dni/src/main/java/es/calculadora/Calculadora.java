package es.calculadora;

public class Calculadora {

private int num1;
private int num2;

public Calculadora () {
	this.num1=num1;
	this.num2=num2;
}

public int Sumar (int num1, int num2) {

	int suma = num1 + num2;
	
	return suma;
	
}

public int Restar (int num1, int num2) {
	int resta = num1 - num2;
	return resta;
	
}

public int Multiplicacion (int num1, int num2) {
	
	int multiplicado = num1 * num2;
	
	return multiplicado;
	
}

public double Division (int num1, int num2) {
	
	if (num2 == 0) {
		throw new ArithmeticException ("no se puede dividir por cero");
	}
	
	double dividido = num1 / num2;
	
	return dividido;
	
}

}
