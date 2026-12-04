package principal;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.ListIterator;
import java.util.Scanner;

import modelo.Alumno;
import modelo.Ciclo;

public class Princpal {

	public static void main(String[] args) {

		ArrayList<Alumno> alumnos = new ArrayList<Alumno>();
		Scanner cs = new Scanner(System.in);
		alumnos.add(new Alumno("Nif1", "Nombre1", null, Ciclo.DAW, true));
		alumnos.add(new Alumno("Nif1", "Nombre1", null, Ciclo.DAM, true));
		alumnos.add(new Alumno("12345678N", "Miguel", LocalDate.of(1992, 05, 12), Ciclo.DAM, false));

	}

	public static void darDeBaja(ArrayList<Alumno> alumnos, Scanner cs) {
		if (alumnos.isEmpty()) {
			System.out.println("AVISO: No hay alumnos introducidos");
			return;
		}
		System.out.println("Introduce el NIF del alumno: ");
		String nif = cs.nextLine();
		boolean encontrado = false;

		ListIterator<Alumno> itAlumno = alumnos.listIterator();
		while (itAlumno.hasNext()) {
			Alumno alumno = itAlumno.next();

			if (alumno.getNif().equalsIgnoreCase(nif)) {

			}

		}

		if (encontrado == false)

		{
			System.out.println("ERROR: No existe ningún alumno con ese NIF");
			return;
		}
		for (Alumno alumno : alumnos) {
			System.out.println(alumno.toString());
		}
	}
}