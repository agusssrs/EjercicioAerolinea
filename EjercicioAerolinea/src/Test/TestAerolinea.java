package Test;

import Modules.Aerolinea;
import java.time.LocalTime;

public class TestAerolinea {
	public static void main(String[] args) {
		Aerolinea a = new Aerolinea("FlySur");

		a.agregarVuelo("Cordoba", LocalTime.of(10,30), 2);
		a.agregarVuelo("Mendoza", LocalTime.of(14,15), 3);

		a.reservarPasaje(1, 111, "Agustin");
		a.reservarPasaje(1, 222, "Lucas");

		a.reservarPasaje(2, 333, "Maria");

		System.out.println(a);

		System.out.println("Vuelo mas lleno:");
		System.out.println(a.vueloMasLleno());

		System.out.println("Vuelos con lugar:");
		System.out.println(a.vuelosConLugar());
	}
}
