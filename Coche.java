// Clase Coche que hereda de Vehiculo
// Representa un coche de reparto con número de puertas
package ejercicio;

public class Coche extends Vehiculo {

    // Atributo adicional propio del coche, privado por buenas prácticas
    private int numeroPuertas;

    // Constructor del Coche
    public Coche(String matricula, String marca, int velocidadMaxima, int numeroPuertas) {
        // Llamamos al constructor de la clase padre (Vehiculo)
        super(matricula, marca, velocidadMaxima);
        this.numeroPuertas = numeroPuertas;
    }

    // Getter para el número de puertas
    public int getNumeroPuertas() {
        return numeroPuertas;
    }

    // Implementación del método abstracto: consumo = velocidadMaxima * 0.05
    // Usamos el getter para acceder al atributo privado de la clase padre
    @Override
    public double calcularConsumo() {
        return getVelocidadMaxima() * 0.05;
    }

    // Sobreescribimos mostrarInfo para añadir el tipo y el número de puertas
    @Override
    public void mostrarInfo() {
        System.out.println("Tipo de vehículo: Coche");
        super.mostrarInfo();
        System.out.println("Número de puertas: " + getNumeroPuertas());
    }
}
