package Evaluacion4;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Loteria {
 private List<Boleto> boletosTotales;
 private int numeroGanador;
 private boolean sorteado;
public Loteria() {
	this.boletosTotales = new ArrayList<>();
	this.sorteado =  false;
}
 public void registrarBoleto(Boleto b) throws  NumeroBoletoRepetidoException{
	for (Boleto existente : boletosTotales) {
		if(existente.getNumero() == b.getNumero()) {
			throw new  NumeroBoletoRepetidoException(b.getNumero());
		}
	}
	boletosTotales.add(b);
 }
 public void realizarSorteo() {
	 if(boletosTotales.isEmpty()) {
		System.out.println("No hay boletos Registrados.");
		return;
	 }
	Random r = new Random();
	int indice = r.nextInt(boletosTotales.size());
	numeroGanador = boletosTotales.get(indice).getNumero();
	sorteado = true;
	System.out.println("�SOrteo realizado! N�mero ganador : " + numeroGanador);
 }
 public void mostrarGanadores() {
	 if(!sorteado) {
		 System.out.println("Primero realiza el sorteo.");
		 return;
	 }
	 boolean hayGanador = false;
	 for(Boleto b: boletosTotales) {
		 if(b.getNumero()== numeroGanador) {
			 System.out.println("Ganador: " +b.getNombreJugador()+" con el boleto # "+ b.getNumero());
			 hayGanador =true;
		 }
	 }
	 if(!hayGanador) {
		 System.out.println("no hubo ganadores");
	 }
 }
}
