package Evaluacion4;

public class Boleto {
private int numero;
private String nombreJugador;
public Boleto(int numero, String nombreJugador) {
	super();
	this.numero = numero;
	this.nombreJugador = nombreJugador;
}
public int getNumero() {
	return numero;
}

public String getNombreJugador() {
	return nombreJugador;
}
@Override
public String toString() {
	return "Boleto [numero=" + numero + ", nombreJugador=" + nombreJugador + "]";
}
}
