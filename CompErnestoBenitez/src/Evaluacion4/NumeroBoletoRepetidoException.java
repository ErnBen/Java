package Evaluacion4;

public class NumeroBoletoRepetidoException extends Exception{
 public NumeroBoletoRepetidoException (int numero) {
	 super("El n�mero de boleto "+ numero+ " ya ha sido registrado.");
 }
}
