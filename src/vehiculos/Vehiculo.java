package vehiculos;

// Clase Padre: Vehiculo
public class Vehiculo {
    
    // Atributos de la Clase Padre
    public String nombreVehiculo = ""; // Heredado por las subclases [cite: 64]
    
    // Método que será heredado
    public String transportar() { // [cite: 65]
        return "Método transportar de la clase Vehiculo";
    }
}