package Evaluacion4;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	List<Jugador> jugadores = new ArrayList<>();
	Loteria loteria = new Loteria();
	boolean salir = false;
	while (!salir) {
		System.out.println("\n====MEN� LOTER�A=====");
		System.out.println("1. Crear jugador");
		System.out.println("2. Comprar boleto");
		System.out.println("3. Mostrar boletos");
		System.out.println("4. Realizar sorteos");
		System.out.println("5. Mostrar ganadores");
		System.out.println("6. Salir");
		System.out.println("Opción: ");
		
		int opcion = sc.nextInt();
		sc.nextLine(); // limpiar buffer
		
	switch (opcion) {
	case 1:
		System.out.print("Nombre del jugador: ");
		String nombre = sc.nextLine();
		jugadores.add(new Jugador(nombre));
		System.out.println("jugador creado.");
		break;
		
	case 2:
		if (jugadores.isEmpty()) {
			System.out.println("Primero crear jugadores.");
			break;
		
		}
		System.out.println("Jugadores:");
		for(int i = 0; i < jugadores.size(); i++) {
	    System.out.println((i + 1) + ". " + jugadores.get(i).getNombre());
	    
		}
		System.out.print("Selecciona jugador: ");
		int idx = sc.nextInt() - 1;
		if (idx < 0 || idx >= jugadores.size()) {
			System.out.println("Indice invalido.");
			break;
		}
		System.out.print(" Numero de boleto (1000-9999): ");
		int numero = sc.nextInt();
		if (numero < 1000 || numero >9999) {
		System.out.println("Numero invalido.");
		break;
		}
		
		Jugador jugador = jugadores.get(idx);
		Boleto nuevo = jugador.comprarBoleto(numero);
		
		try {
			loteria.registrarBoleto(nuevo);
			System.out.println("Boleto comprado exitosamente");
		} catch (NumeroBoletoRepetidoException e) {
			System.out.println("Error: " + e.getMessage());
			jugador.getBoletos().remove(nuevo);
		}
		break;
		
	case 3:
		for(Jugador j : jugadores) {
			j.mostrarBoletos();
		}
		break;
	case 4:
		loteria.realizarSorteo();
		break;
	case 5:
		loteria.mostrarGanadores();
		break;
	case 6:
		salir = true;
		break;
		default:
			System.out.print("Opcion invalida.");
	}
	}
	sc.close();
	System.out.print("Fin del programa");
}
}
