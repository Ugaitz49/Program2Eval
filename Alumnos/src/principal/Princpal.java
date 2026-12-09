package principal;

import java.time.LocalDate;
import java.time.Period;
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
		int opcion;
		do {
			System.out.println("1- Matricular alumno/a/s");
			System.out.println("2- Listado de alumno/a/s");
			System.out.println("3- Listado de toda la información disponible de un alumno/a");
			System.out.println("4- Modificar los datos de un alumno");
			System.out.println("5- Modificar el  campo repetidor de los alumnos de DAW con una edad determinada");
			System.out.println("6- Dar de baja a un alumno/a");
			System.out.println("7- Salir del Programa");

			System.out.println("Elija una opcion: ");
			opcion = cs.nextInt();
			cs.nextLine(); // limpiar el intro que deja nextInt

			while (opcion < 1 || opcion > 7) {
				System.out.println("Intoduce un numero valido: ");
				opcion = cs.nextInt();
				cs.nextLine();
			}
			switch (opcion) {
			case 1:
				matricular(alumnos, cs);
				break;
			case 2:
				listado(alumnos);
				break;
			case 3:
				listadoUnAlumno(alumnos, cs);
				break;
			case 4:
				modificarDatos(alumnos, cs);
				break;
			case 5:
				modificarRepetidor(alumnos, cs);
				break;
			case 6:
				darDeBaja(alumnos, cs);
				break;
			}
		} while (opcion != 7);

		cs.close();
	}



	public static boolean hayAlumnos(ArrayList<Alumno> alumnos) {
		if (alumnos.isEmpty()) {
			System.out.println("AVISO: No hay alumnos introducidos");
			return false;
		}
		return true;
	}

	public static Ciclo leerCiclo(Scanner cs) {
		Ciclo ciclo = null;
		do {
			System.out.println("Ciclo (DAM/DAW): ");
			try {
				ciclo = Ciclo.valueOf(cs.nextLine().toUpperCase());
			} catch (IllegalArgumentException e) {
				System.out.println("ERROR: Ciclo no válido");
			}
		} while (ciclo == null);
		return ciclo;
	}

	public static LocalDate leerFecha(Scanner cs) {
		LocalDate fecha = null;
		do {
			System.out.println("Fecha nacimiento (AAAA-MM-DD): ");
			try {
				fecha = LocalDate.parse(cs.nextLine());
			} catch (Exception e) {
				System.out.println("ERROR: Fecha no válida");
			}
		} while (fecha == null);
		return fecha;
	}

	public static boolean leerSiNo(Scanner cs, String mensaje) {
		String respuesta;
		do {
			System.out.println(mensaje + " (s/n): ");
			respuesta = cs.nextLine();
		} while (!respuesta.equalsIgnoreCase("s") && !respuesta.equalsIgnoreCase("n"));
		return respuesta.equalsIgnoreCase("s");
	}

	

	public static void matricular(ArrayList<Alumno> alumnos, Scanner cs) {
		do {
			System.out.println("Introduce el NIF del alumno: ");
			String nif = cs.nextLine();


			Alumno existente = null;
			int matriculas = 0;
			for (Alumno alumno : alumnos) {
				if (alumno.getNif().equalsIgnoreCase(nif)) {
					existente = alumno;
					matriculas++;
				}
			}

			if (matriculas >= 2) {
				System.out.println("Alumno/a ya introducido");
			} else if (matriculas == 1) {
				
				Ciclo otroCiclo = (existente.getCiclo() == Ciclo.DAM) ? Ciclo.DAW : Ciclo.DAM;
				System.out.println("El alumno/a ya está en " + existente.getCiclo() + ". Se matriculará en " + otroCiclo);
				boolean repetidor = leerSiNo(cs, "¿Es repetidor/a?");
				alumnos.add(new Alumno(existente.getNif(), existente.getNombre(), existente.getFechaNac(),
						otroCiclo, repetidor));
				System.out.println("Matrícula realizada");
			} else {
				System.out.println("Nombre: ");
				String nombre = cs.nextLine();
				LocalDate fecha = leerFecha(cs);
				Ciclo ciclo = leerCiclo(cs);
				boolean repetidor = leerSiNo(cs, "¿Es repetidor/a?");
				alumnos.add(new Alumno(nif, nombre, fecha, ciclo, repetidor));
				System.out.println("Matrícula realizada");
			}
		} while (leerSiNo(cs, "¿Quieres matricular otro alumno/a?"));
	}

	

	public static void listado(ArrayList<Alumno> alumnos) {
		if (!hayAlumnos(alumnos)) {
			return;
		}
		for (Alumno alumno : alumnos) {
			System.out.println(alumno.toString());
		}
	}

	

	public static void listadoUnAlumno(ArrayList<Alumno> alumnos, Scanner cs) {
		if (!hayAlumnos(alumnos)) {
			return;
		}
		System.out.println("Introduce el NIF del alumno: ");
		String nif = cs.nextLine();
		boolean encontrado = false;

		for (Alumno alumno : alumnos) {
			if (alumno.getNif().equalsIgnoreCase(nif)) {
				System.out.println(alumno.toString());
				encontrado = true;
			}
		}

		if (!encontrado) {
			System.out.println("ERROR: No existe ningún alumno con ese NIF");
		}
	}

	

	public static void modificarDatos(ArrayList<Alumno> alumnos, Scanner cs) {
		if (!hayAlumnos(alumnos)) {
			return;
		}
		System.out.println("Introduce el NIF del alumno: ");
		String nif = cs.nextLine();

		boolean encontrado = false;
		String nombre = null;
		LocalDate fecha = null;

		for (Alumno alumno : alumnos) {
			if (alumno.getNif().equalsIgnoreCase(nif)) {
				if (!encontrado) {
					
					System.out.println("Nuevo nombre: ");
					nombre = cs.nextLine();
					fecha = leerFecha(cs);
					encontrado = true;
				}
				alumno.setNombre(nombre);
				alumno.setFechaNac(fecha);
			
				alumno.setRepetidor(leerSiNo(cs, "¿Es repetidor/a en " + alumno.getCiclo() + "?"));
			}
		}

		if (!encontrado) {
			System.out.println("ERROR: No existe ningún alumno con ese NIF");
		} else {
			System.out.println("Datos modificados");
		}
	}

	public static void modificarRepetidor(ArrayList<Alumno> alumnos, Scanner cs) {
		if (!hayAlumnos(alumnos)) {
			return;
		}
		System.out.println("Introduce la edad: ");
		int edad = cs.nextInt();
		cs.nextLine();

		boolean encontrado = false;
		for (Alumno alumno : alumnos) {
			if (alumno.getCiclo() == Ciclo.DAW && alumno.getFechaNac() != null) {
				int edadAlumno = Period.between(alumno.getFechaNac(), LocalDate.now()).getYears();
				if (edadAlumno == edad) {
					alumno.setRepetidor(leerSiNo(cs, "¿Es repetidor/a " + alumno.getNombre() + "?"));
					encontrado = true;
				}
			}
		}

		if (!encontrado) {
			System.out.println("ERROR: No existen alumnos de DAW con esa edad");
		}
	}



	public static void darDeBaja(ArrayList<Alumno> alumnos, Scanner cs) {
		if (!hayAlumnos(alumnos)) {
			return;
		}
		System.out.println("Introduce el NIF del alumno: ");
		String nif = cs.nextLine();
		boolean encontrado = false;

		
		for (Alumno alumno : alumnos) {
			if (alumno.getNif().equalsIgnoreCase(nif)) {
				System.out.println(alumno.toString());
				encontrado = true;
			}
		}

		if (!encontrado) {
			System.out.println("ERROR: No existe ningún alumno con ese NIF");
			return;
		}

		
		Ciclo cicloBaja = leerCiclo(cs);

		if (leerSiNo(cs, "¿Seguro que quieres dar de baja al alumno/a en " + cicloBaja + "?")) {
			boolean borrado = false;
			ListIterator<Alumno> itAlumno = alumnos.listIterator();
			while (itAlumno.hasNext()) {
				Alumno alumno = itAlumno.next();
				if (alumno.getNif().equalsIgnoreCase(nif) && alumno.getCiclo() == cicloBaja) {
					itAlumno.remove();
					borrado = true;
				}
			}
			if (borrado) {
				System.out.println("Alumno/a dado de baja");
			} else {
				System.out.println("ERROR: El alumno/a no está matriculado en " + cicloBaja);
			}
		} else {
			System.out.println("Baja cancelada");
		}
	}
}