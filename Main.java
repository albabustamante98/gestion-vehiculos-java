package ejercicio;
import java.util.ArrayList;
import java.util.List;

// Clase principal del programa de gestión de vehículos
public class Main {

    public static void main(String[] args) {

        // Creamos una lista de vehículos (puede contener Coches y Camiones)
        List<Vehiculo> listaVehiculos = new ArrayList<>();

        // Creamos un objeto Coche y lo añadimos a la lista
        Coche coche1 = new Coche("1234-ABC", "Toyota", 180, 5);
        listaVehiculos.add(coche1);

        // Creamos otro Coche y lo añadimos a la lista
        Coche coche2 = new Coche("5678-DEF", "Seat", 160, 3);
        listaVehiculos.add(coche2);

        // Creamos un objeto Camión y lo añadimos a la lista
        Camion camion1 = new Camion("9999-XYZ", "Volvo", 120, 10.5);
        listaVehiculos.add(camion1);

        // Recorremos la lista y mostramos la información y consumo de cada vehículo
        System.out.println("=== SISTEMA DE GESTIÓN DE VEHÍCULOS ===\n");
        for (Vehiculo v : listaVehiculos) {
            v.mostrarInfo();
            System.out.println(); // Línea en blanco para separar cada vehículo
        }
    }
}
