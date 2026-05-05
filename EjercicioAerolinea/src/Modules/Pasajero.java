package Modules;

public class Pasajero {
	private int dni;
	private String nombre;
	
	public Pasajero(int dni, String nombre) {
		this.dni = dni;
		this.nombre = nombre;
	}

	public int getDni() {
		return dni;
	}

	public void setDni(int dni) {
		this.dni = dni;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	@Override
	public String toString() {
		return "Pasajero: dni=" + dni + "| nombre=" + nombre+"\n";
	}
	
	
}
