package principal;


import java.util.ArrayList;


import medieval.Ataque;
import medieval.Campesino;
import medieval.Mago;
import medieval.Personaje;
import medieval.Soldado;


public class evu {


	public static void main(String[] args) {
		Personaje[] p = new Personaje[3];
		rellenarArray(p);
		recorrerArrayMostrandoCampesino(p);
		System.out.println("Numero de personajes creados: " + Personaje.getNumeroPersonajes());


		ArrayList<Personaje> personaajesAL = new ArrayList<Personaje>();
		// rellenar
		for (int i = 0; i < 4; i++) {
			personaajesAL.add(new Campesino("campesino" + i, 5, 55, "hoz", 20));
		}
		// borrar
		personaajesAL.remove(1);
		// mostrar
		for (int i = 0; i < personaajesAL.size(); i++) {
			if (personaajesAL.get(i) != null) {
				System.out.println(personaajesAL.get(i).presentarse());
			} else
				System.out.println("Es null");
		}
	}


	public static void rellenarArray(Personaje[] p) {
		p[0] = new Mago("Pepe", 5, 55, 10, Ataque.FUEGO);
		p[1] = new Soldado("Universal", 5, 55, "lanza", 35);
		p[1] = new Campesino("Paco", 5, 55, "hoz", 20);
	}


	public static void recorrerArrayMostrandoCampesino(Personaje[] p) {
		for (int i = 0; i < p.length; i++) {
			if (p[i] != null && p[i] instanceof Campesino) {
				System.out.println(p[i].presentarse());
			}
		}
	}


}