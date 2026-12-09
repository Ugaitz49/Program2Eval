package modelo;

import java.time.LocalDate;

public class Alumno {
	public String getNif() {
		return nif;
	}

	public void setNif(String nif) {
		this.nif = nif;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public LocalDate getFechaNac() {
		return fechaNac;
	}

	public void setFechaNac(LocalDate fechaNac) {
		this.fechaNac = fechaNac;
	}

	public Ciclo getCiclo() {
		return ciclo;
	}

	public void setCiclo(Ciclo ciclo) {
		this.ciclo = ciclo;
	}

	public boolean isRepetidor() {
		return repetidor;
	}

	public void setRepetidor(boolean repetidor) {
		this.repetidor = repetidor;
	}

	private String nif;
	private String nombre;
	private LocalDate fechaNac;
	private Ciclo ciclo;
	private boolean repetidor;

	public Alumno(String nif, String nombre, LocalDate fechaNac, Ciclo ciclo, boolean repetidor) {
		super();
		this.nif = nif;
		this.nombre = nombre;
		this.fechaNac = fechaNac;
		this.ciclo = ciclo;
		this.repetidor = repetidor;
	}

	@Override
	public String toString() {
		return "Alumno [nif=" + nif + ", nombre=" + nombre + ", fechaNac=" + fechaNac + ", ciclo=" + ciclo
				+ ", repetidor=" + repetidor + "]";
	}
}
