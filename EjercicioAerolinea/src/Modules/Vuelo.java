package Modules;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Vuelo {
	private int idVuelo;
	private String destino;
	private LocalTime horario;
	private int capacidadMaxima;
	private List<Pasajero> pasajeros;
	
	public Vuelo(int idVuelo, String destino, LocalTime horario, int capacidadMaxima) {
		this.idVuelo = idVuelo;
		this.destino = destino;
		this.horario = horario;
		this.capacidadMaxima = capacidadMaxima;
		pasajeros = new ArrayList<Pasajero>();
	}
	
	public boolean hayLugar() {
		return pasajeros.size()<capacidadMaxima;
	}
	
	public int cantidadAsientosLibres() {
		int cantidad = capacidadMaxima - pasajeros.size();
		return cantidad;
	}
	
	public Pasajero traerPasajero(int dni){
		Pasajero aux = null;
		int i =0;
		
		while(i<pasajeros.size() && aux == null) {
			if(pasajeros.get(i).getDni() == dni) {
				aux = pasajeros.get(i);
			}
			i++;
		}
		return aux;
	}
	
	public boolean agregarPasajero(int dni, String nombre) {
		boolean agregado = false;
		
		if(hayLugar() && traerPasajero(dni) == null) {
			pasajeros.add(new Pasajero(dni, nombre));
			agregado = true;
		}
		
		return agregado;
	}

	public int getIdVuelo() {
		return idVuelo;
	}

	public void setIdVuelo(int idVuelo) {
		this.idVuelo = idVuelo;
	}

	public String getDestino() {
		return destino;
	}

	public void setDestino(String destino) {
		this.destino = destino;
	}

	public LocalTime getHorario() {
		return horario;
	}

	public void setHorario(LocalTime horario) {
		this.horario = horario;
	}

	public int getCapacidadMaxima() {
		return capacidadMaxima;
	}

	public void setCapacidadMaxima(int capacidadMaxima) {
		this.capacidadMaxima = capacidadMaxima;
	}

	public List<Pasajero> getPasajeros() {
		return pasajeros;
	}

	public void setPasajeros(List<Pasajero> pasajeros) {
		this.pasajeros = pasajeros;
	}

	@Override
	public String toString() {
		return "Vuelo: idVuelo=" + idVuelo + "| destino=" + destino + "| horario=" + horario + "| capacidadMaxima="
				+ capacidadMaxima + "| pasajeros=" + pasajeros + "";
	}
	
	
}
