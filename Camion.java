// Clase Camión que hereda de Vehiculo
// Representa un camión de reparto con carga máxima en toneladas
package ejercicio;

public class Camion extends Vehiculo {

    // Atributo adicional propio del camión, privado por buenas prácticas
    private double cargaMaxima; // en toneladas

    // Constructor del Camión
    public Camion(String matricula, String marca, int velocidadMaxima, double cargaMaxima) {
        // Llamamos al constructor de la clase padre (Vehiculo)
        super(matricula, marca, velocidadMaxima);
        this.cargaMaxima = cargaMaxima;
    }

    // Getter para la carga máxima
    public double getCargaMaxima() {
        return cargaMaxima;
    }

    // Implementación del método abstracto: consumo = velocidadMaxima * 0.1 + cargaMaxima * 2
    // Usamos el getter para acceder al atributo privado de la clase padre
    @Override
    public double calcularConsumo() {
        return getVelocidadMaxima() * 0.1 + getCargaMaxima() * 2;
    }

    // Sobreescribimos mostrarInfo para añadir el tipo y la carga máxima
    @Override
    public void mostrarInfo() {
        System.out.println("Tipo de vehículo: Camión");
        super.mostrarInfo();
        System.out.println("Carga máxima: " + getCargaMaxima() + " toneladas");
    }
}
