// Clase abstracta que representa un vehículo genérico del sistema de logística
package ejercicio;

public abstract class Vehiculo {

    // Atributos privados: encapsulados correctamente, solo accesibles mediante getters
    private String matricula;
    private String marca;
    private int velocidadMaxima;

    // Constructor de la clase abstracta Vehiculo
    public Vehiculo(String matricula, String marca, int velocidadMaxima) {
        this.matricula = matricula;
        this.marca = marca;
        this.velocidadMaxima = velocidadMaxima;
    }

    // Getters para acceder a los atributos privados desde fuera o desde las subclases
    public String getMatricula() {
        return matricula;
    }

    public String getMarca() {
        return marca;
    }

    public int getVelocidadMaxima() {
        return velocidadMaxima;
    }

    // Método abstracto que cada subclase debe implementar para calcular su consumo
    public abstract double calcularConsumo();

    // Método concreto que muestra la información del vehículo por pantalla
    // Usa los getters para acceder a los atributos privados
    public void mostrarInfo() {
        System.out.println("=== Información del Vehículo ===");
        System.out.println("Matrícula: " + getMatricula());
        System.out.println("Marca: " + getMarca());
        System.out.println("Velocidad máxima: " + getVelocidadMaxima() + " km/h");
        System.out.println("Consumo estimado: " + calcularConsumo() + " L/100km");
    }
}
