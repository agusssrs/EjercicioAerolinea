package Modules;

import java.util.ArrayList;
import java.util.List;
import java.time.LocalTime;

public class Aerolinea {
	private String nombre;
	private List<Vuelo> vuelos;
	
	public Aerolinea(String nombre) {
		this.nombre = nombre;
		vuelos = new ArrayList<Vuelo>();
	}
	
	public boolean agregarVuelo(String destino, LocalTime horario, int capacidad) {
		int idVuelo = 0;
		
		if(vuelos.size()>0) {
			idVuelo = vuelos.get(vuelos.size() - 1).getIdVuelo() + 1;
		}
		
		Vuelo nuevoVuelo = new Vuelo(idVuelo, destino, horario, capacidad);
		return vuelos.add(nuevoVuelo);
	}
	
	public Vuelo traerVuelo(int idVuelo) {
		int i = 0;
		Vuelo aux = null;
		
		while(i<vuelos.size() && aux == null) {
			if(vuelos.get(i).getIdVuelo() == idVuelo) {
				aux = vuelos.get(i);
			}
			i++;
		}
		
		return aux;
	}
	
	public boolean reservarPasaje(int idVuelo, int dni, String nombre) {
		boolean reservado = false;
		Vuelo v = traerVuelo(idVuelo);
		
		if(v != null) {
			v.agregarPasajero(dni, nombre);
			reservado = true;
		}
		
		return reservado;
	}
	
	public Vuelo vueloMasLleno() {
		Vuelo aux = null;
		
		for(int i = 0; i < vuelos.size(); i++) {
			if(i == 0) {
				aux = vuelos.get(i);
			} else {
				if(vuelos.get(i).getPasajeros().size() > aux.getPasajeros().size()) {
					aux = vuelos.get(i);
				}
			}
		}
		
		return aux;
	}
	
	public List <Vuelo> vuelosConLugar(){
		List<Vuelo> listaAux = new ArrayList<Vuelo>();
		
		for(int i = 0; i < vuelos.size(); i++) {
			if(vuelos.get(i).hayLugar() == true) {
				listaAux.add(vuelos.get(i));
			}
		}
		
		return listaAux;
	}
	
	@Override
	public String toString() {

		String salida = "AEROLINEA: " + nombre + "\n\n";

		for(int i=0; i<vuelos.size(); i++) {
			salida += vuelos.get(i) + "\n";
		}

		return salida;
	}
}
