package Evaluacion4;

import java.util.ArrayList;
import java.util.List;

public class Jugador implements IParticipanteLoteria {
	private String nombre;
	private List<Boleto> boletos;
	public Jugador(String nombre) {
		super();
		this.nombre = nombre;
		this.boletos = new ArrayList<>();
	}
	     @Override
	    public String getNombre() {
	    	return nombre;
	    }
		public List<Boleto> getBoletos() {
			return boletos;
		}
	
		public Boleto comprarBoleto(int numero) {
			Boleto nuevo = new Boleto(numero, nombre);
			boletos.add(nuevo);
			return nuevo;
		}
		@Override
		public void mostrarBoletos() {
			if(boletos.isEmpty()) {
				System.out.println(nombre +"no tiene boletos.");
			}else {
				System.out.println("Boletos de "+ nombre+ ":");
				for(Boleto b : boletos) {
					System.out.println(" - "+ b);
			}
		}	
	}
}
